package com.escapees.my_room.domain.diary.dto;

import com.escapees.my_room.domain.diary.entity.DiaryCompanion;

public record CompanionResponse(
        Long friendUserId,
        String name
) {
    public static CompanionResponse from(DiaryCompanion companion) {
        return new CompanionResponse(companion.getFriendUserId(), companion.getName());
    }
}
