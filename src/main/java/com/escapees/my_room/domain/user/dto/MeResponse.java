package com.escapees.my_room.domain.user.dto;

import com.escapees.my_room.domain.user.entity.User;

public record MeResponse(
        Long userId,
        String nickname,
        Boolean wishPublic
) {
    public static MeResponse from(User user) {
        return new MeResponse(user.getUserId(), user.getNickname(), user.isWishPublic());
    }
}
