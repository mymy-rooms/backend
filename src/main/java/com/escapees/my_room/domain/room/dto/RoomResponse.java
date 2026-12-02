package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomCategory;

import java.util.List;

public record RoomResponse(
        Long roomId,
        Long storeId,
        String roomName,
        List<RoomCategory> categories
) {
    public static RoomResponse from(Room room) {
        return new RoomResponse(
                room.getRoomId(),
                room.getStoreId(),
                room.getRoomName(),
                room.getCategories()
        );
    }

}
