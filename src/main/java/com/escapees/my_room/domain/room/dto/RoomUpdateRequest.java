package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.room.enums.RoomCategory;
import com.escapees.my_room.domain.room.enums.RoomStatus;

import java.util.List;

public record RoomUpdateRequest(
        String roomName,
        List<RoomCategory> categories,
        RoomStatus status
) {
}
