package com.escapees.my_room.domain.user.dto;

import com.escapees.my_room.domain.user.entity.User;

public record SignUpResponse(
        Long userId,
        String username,
        String nickname
) {
    public static SignUpResponse from(User user) {
        return new SignUpResponse(user.getUserId(), user.getUsername(), user.getNickname());
    }
}
