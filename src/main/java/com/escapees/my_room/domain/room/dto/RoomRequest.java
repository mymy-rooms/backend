package com.escapees.my_room.domain.room.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record RoomRequest(
        @NotNull(message = "매장은 필수입니다.")
        Long storeId,
        @NotBlank @Size(max = 80) String roomName,
        @NotNull(message = "카테고리는 필수입니다.")
        List<Long> categoryIds
) {
}
