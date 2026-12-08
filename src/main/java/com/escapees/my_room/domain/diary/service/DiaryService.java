package com.escapees.my_room.domain.diary.service;

import com.escapees.my_room.domain.diary.dto.CompanionRequest;
import com.escapees.my_room.domain.diary.dto.DiaryRequest;
import com.escapees.my_room.domain.diary.dto.DiaryResponse;
import com.escapees.my_room.domain.diary.dto.DiaryUpdateRequest;
import com.escapees.my_room.domain.diary.entity.Diary;
import com.escapees.my_room.domain.diary.entity.DiaryCompanion;
import com.escapees.my_room.domain.diary.repository.DiaryCompanionRepository;
import com.escapees.my_room.domain.diary.repository.DiaryRepository;
import com.escapees.my_room.global.exception.BusinessException;
import com.escapees.my_room.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DiaryService {

    private final DiaryRepository diaryRepository;
    private final DiaryCompanionRepository companionRepository;

    @Transactional
    public DiaryResponse create(Long userId, DiaryRequest request) {
        Diary diary = diaryRepository.save(Diary.create(userId, request.roomName(), request.storeName(), request.score(), request.scary(), request.playedAt(), request.memo()));
        List<DiaryCompanion> companions = saveCompanions(userId, diary.getDiaryId(), request.companions());
        return DiaryResponse.from(diary, companions);
    }

    public List<DiaryResponse> getDiaries(Long userId) {
        List<Diary> diaries = diaryRepository.findByUserIdAndDeletedAtIsNullOrderByPlayedAtDescCreatedAtDesc(userId);
        List<Long> ids = diaries.stream().map(Diary::getDiaryId).toList();
        Map<Long, List<DiaryCompanion>> byDiary = companionRepository.findByDiaryIdIn(ids).stream()
                .collect(Collectors.groupingBy(DiaryCompanion::getDiaryId));
        return diaries.stream().map(d -> DiaryResponse.from(d, byDiary.getOrDefault(d.getDiaryId(), List.of()))).toList();
    }

    public DiaryResponse getDiary(Long userId, Long diaryId) {
        Diary diary = findDiary(userId, diaryId);
        List<DiaryCompanion> companions = companionRepository.findByDiaryId(diaryId);
        return DiaryResponse.from(diary, companions);
    }

    @Transactional
    public DiaryResponse update(Long userId, Long diaryId, DiaryUpdateRequest request) {
        Diary diary = findDiary(userId, diaryId);
        diary.update(request.roomName(), request.storeName(), request.score(), request.scary(), request.playedAt(), request.memo());
        List<DiaryCompanion> companions;
        if (request.companions() != null) {
            companionRepository.deleteByDiaryId(diaryId);
            companions = saveCompanions(userId, diaryId, request.companions());
        } else {
            companions = companionRepository.findByDiaryId(diaryId);
        }
        return DiaryResponse.from(diary, companions);
    }

    @Transactional
    public void delete(Long userId, Long diaryId) {
        Diary diary = findDiary(userId, diaryId);
        diary.markDeleted(userId);
    }

    private Diary findDiary(Long userId, Long diaryId) {
        return diaryRepository.findByUserIdAndDiaryIdAndDeletedAtIsNull(userId, diaryId)
                .orElseThrow(() -> new BusinessException(ErrorCode.DIARY_NOT_FOUND));
    }

    private List<DiaryCompanion> saveCompanions(Long userId, Long diaryId, List<CompanionRequest> requests) {
        if (requests == null || requests.isEmpty()) return List.of();
        List<DiaryCompanion> list = requests.stream().map(r -> {
            boolean hasFriend = r.friendUserId() != null;
            boolean hasName = r.name() != null && !r.name().isBlank();
            if (!hasFriend && !hasName) throw new BusinessException(ErrorCode.INVALID_COMPANION);
            return DiaryCompanion.of(diaryId, r.friendUserId(), r.name());
        }).toList();
        return companionRepository.saveAll(list);
    }
}
