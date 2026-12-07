package com.escapees.my_room.domain.friend.dto;

import com.escapees.my_room.domain.friend.entity.Friend;
import com.escapees.my_room.domain.user.entity.User;

public record FriendResponse(
        Long friendId,
        Long userId,
        String nickname
) {
    public static FriendResponse of(Friend friend, User other) {
        return new FriendResponse(
                friend.getFriendId(),
                other.getUserId(),
                other.getNickname()
        );
    }
}
