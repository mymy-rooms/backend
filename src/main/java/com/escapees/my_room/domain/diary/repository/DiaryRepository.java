package com.escapees.my_room.domain.diary.repository;

import com.escapees.my_room.domain.diary.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface DiaryRepository extends JpaRepository<Diary, Long> {
    List<Diary> findByUserIdAndDeletedAtIsNullOrderByCreatedAtDesc(Long userId);

    Optional<Diary> findByUserIdAndDiaryIdAndDeletedAtIsNull(Long userId, Long diaryId);

    List<Diary> findByUserIdAndDeletedAtIsNullOrderByPlayedAtDescCreatedAtDesc(Long userId);
}
