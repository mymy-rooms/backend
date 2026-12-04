package com.escapees.my_room.domain.friend.dto;

public record FriendRequestResponse(
        Long friendId,
        boolean autoAccepted
) {
}
