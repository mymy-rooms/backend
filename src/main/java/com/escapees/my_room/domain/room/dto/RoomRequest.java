package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.room.enums.RoomCategory;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RoomRequest(
        Long storeId,
        String roomName,
        @NotNull(message = "카테고리는 필수입니다.")
        List<RoomCategory> categories
) {
}
