package com.escapees.my_room.domain.user.dto;

import com.escapees.my_room.domain.user.entity.User;

public record UserSearchResponse(
        Long userId,
        String nickname
) {
    public static UserSearchResponse from(User user) {
        return new UserSearchResponse(user.getUserId(), user.getNickname());
    }
}
