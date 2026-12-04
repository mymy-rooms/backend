package com.escapees.my_room.domain.user.dto;

import jakarta.validation.constraints.NotBlank;

public record SignUpRequest(
        @NotBlank
        String username,
        @NotBlank
        String password,
        @NotBlank
        String nickname
) {
}
