package com.escapees.my_room.domain.friend.dto;

import com.escapees.my_room.domain.wish.dto.FriendWishResponse;

import java.util.List;

public record FriendDetailResponse(
        Long friendId,
        Long userId,
        String nickname,
        boolean wishPublic,
        List<FriendWishResponse> wishes
) {
}
