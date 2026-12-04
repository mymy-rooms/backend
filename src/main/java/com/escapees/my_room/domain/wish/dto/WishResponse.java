package com.escapees.my_room.domain.wish.dto;

import com.escapees.my_room.domain.wish.entity.Wish;

import java.time.LocalDateTime;

public record WishResponse(
        Long wishId,
        Long userId,
        Long roomId,
        String roomName,
        String storeName,
        boolean isDone,
        LocalDateTime doneAt
) {
    public static WishResponse of(Wish wish, String roomName, String storeName) {
        return new WishResponse(wish.getWishId(),
                wish.getUserId(),
                wish.getRoomId(),
                roomName,
                storeName,
                wish.isDone(),
                wish.getDoneAt());
    }
}
