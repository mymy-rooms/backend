package com.escapees.my_room.domain.diary.repository;

import com.escapees.my_room.domain.diary.entity.DiaryCompanion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface DiaryCompanionRepository extends JpaRepository<DiaryCompanion, Long> {
    List<DiaryCompanion> findByDiaryId(Long diaryId);
    List<DiaryCompanion> findByDiaryIdIn(Collection<Long> diaryIds);
    void deleteByDiaryId(Long diaryId);
}
