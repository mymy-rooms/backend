package com.escapees.my_room.domain.user.dto;

import jakarta.validation.constraints.NotNull;

public record UserSettingRequest(
        @NotNull Boolean wishPublic
) {
}
