package com.escapees.my_room.domain.wish.dto;

public record FriendWishResponse(
        Long roomId,
        String roomName,
        String storeName,
        boolean isDone
) {
}
