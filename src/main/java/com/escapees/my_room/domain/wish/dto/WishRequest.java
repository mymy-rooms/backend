package com.escapees.my_room.domain.wish.dto;

import jakarta.validation.constraints.NotNull;

public record WishRequest(
        @NotNull(message = "테마 ID는 필수입니다.")
        Long roomId,
        String memo
) {
}
