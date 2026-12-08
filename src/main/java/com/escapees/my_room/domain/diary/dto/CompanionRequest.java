package com.escapees.my_room.domain.diary.dto;

import jakarta.validation.constraints.Size;

public record CompanionRequest(
        Long friendUserId,
        @Size(max = 50) String name
) {
}
