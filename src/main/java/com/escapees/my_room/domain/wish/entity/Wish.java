package com.escapees.my_room.domain.wish.entity;

import com.escapees.my_room.global.common.Timestamped;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Builder(access = AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "wishes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "room_id"}))
public class Wish extends Timestamped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wishId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long roomId;

    @Column
    private boolean isDone;

    @Column
    private LocalDateTime doneAt;

    public static Wish create(Long userId, Long roomId) {
        return Wish.builder()
                .userId(userId)
                .roomId(roomId)
                .isDone(false)
                .build();
    }

    public void markDone() {
        this.isDone = true;
        this.doneAt = LocalDateTime.now();
    }
}