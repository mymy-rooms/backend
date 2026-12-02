package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.room.enums.RoomCategory;

import java.util.List;

public record RoomRequest(
        Long storeId,
        String roomName,
        List<RoomCategory> categories
) {
}
