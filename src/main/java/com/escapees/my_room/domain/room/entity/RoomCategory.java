package com.escapees.my_room.domain.room.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder(access = AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "room_categories",
        uniqueConstraints = @UniqueConstraint(columnNames = {"room_id", "category_id"}))
public class RoomCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomCategoryId;

    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private Long categoryId;

    public static RoomCategory create(Long roomId, Long categoryId) {
        return RoomCategory.builder()
                .roomId(roomId)
                .categoryId(categoryId)
                .build();
    }
}
