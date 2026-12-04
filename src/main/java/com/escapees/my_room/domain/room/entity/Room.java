package com.escapees.my_room.domain.room.entity;

import com.escapees.my_room.domain.room.enums.RoomCategory;
import com.escapees.my_room.domain.room.enums.RoomStatus;
import com.escapees.my_room.global.common.Timestamped;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Builder(access = AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "rooms")
public class Room extends Timestamped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    @Column
    private Long storeId;

    @Column
    private String roomName;

    @Column(nullable = false)
    private List<RoomCategory> categories;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomStatus status;

    public static Room create(Long storeId, String roomName, List<RoomCategory> categories) {
        return Room.builder()
                .storeId(storeId)
                .roomName(roomName)
                .categories(categories)
                .status(RoomStatus.ACTIVE)
                .build();
    }

    public void update(String roomName, List<RoomCategory> categories, RoomStatus status) {
        if (roomName != null) this.roomName = roomName;
        if (categories != null) this.categories = categories;
        if (status != null) this.status = status;
    }
}
