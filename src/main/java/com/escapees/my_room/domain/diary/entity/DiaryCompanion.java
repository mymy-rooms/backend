package com.escapees.my_room.domain.diary.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "diary_companions", indexes = @Index(columnList = "diaryId"))
public class DiaryCompanion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long diaryId;

    @Column
    private Long friendUserId;

    @Column(length = 50)
    private String name;

    private DiaryCompanion(Long diaryId, Long friendUserId, String name) {
        this.diaryId = diaryId;
        this.friendUserId = friendUserId;
        this.name = name;
    }

    public static DiaryCompanion of(Long diaryId, Long friendUserId, String name) {
        return new DiaryCompanion(diaryId, friendUserId, name);
    }
}
