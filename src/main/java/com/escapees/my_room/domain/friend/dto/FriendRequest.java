package com.escapees.my_room.domain.friend.dto;

import jakarta.validation.constraints.NotNull;

public record FriendRequest(
        @NotNull(message = "친구 대상은 필수입니다.")
        Long toUserId
) {
}
