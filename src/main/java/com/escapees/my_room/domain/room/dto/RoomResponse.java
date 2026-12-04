package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomCategory;

import java.util.List;

public record RoomResponse(
        Long roomId,
        Long storeId,
        String storeName,
        String roomName,
        List<RoomCategory> categories
) {
    public static RoomResponse of(String storeName, Room room) {
        return new RoomResponse(
                room.getRoomId(),
                room.getStoreId(),
                storeName,
                room.getRoomName(),
                room.getCategories()
        );
    }

}
