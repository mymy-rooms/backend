package com.escapees.my_room.domain.diary.dto;

import com.escapees.my_room.domain.diary.entity.Diary;
import com.escapees.my_room.domain.diary.entity.DiaryCompanion;

import java.time.LocalDate;
import java.util.List;

public record DiaryResponse(
        Long diaryId,
        Long userId,
        String roomName,
        String storeName,
        List<CompanionResponse> companions,
        Double score,
        Double scary,
        LocalDate playedAt,
        String memo
) {
    public static DiaryResponse from(Diary diary, List<DiaryCompanion> companions) {
        return new DiaryResponse(
                diary.getDiaryId(),
                diary.getUserId(),
                diary.getRoomName(),
                diary.getStoreName(),
                companions.stream().map(CompanionResponse::from).toList(),
                diary.getScore(),
                diary.getScary(),
                diary.getPlayedAt(),
                diary.getMemo()
        );
    }
}
