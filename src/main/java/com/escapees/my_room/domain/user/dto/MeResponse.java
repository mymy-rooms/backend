package com.escapees.my_room.domain.user.dto;

public record MeResponse(
        Long userId,
        String nickname,
        Boolean wishPublic
) {
}
