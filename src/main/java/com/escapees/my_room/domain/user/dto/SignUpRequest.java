package com.escapees.my_room.domain.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SignUpRequest(
        @NotBlank(message = "아이디는 필수입니다.")
        @Pattern(
                regexp = "^[a-z0-9]{4,20}$",
                message = "아이디는 영문 소문자와 숫자로 구성된 4~20자여야 합니다."
        )
        String username,
        @NotBlank(message = "비밀번호는 필수입니다.")
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?\\\\|`~])[A-Za-z\\d!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?\\\\|`~]{8,30}$",
                message = "비밀번호는 영문, 숫자, 특수문자를 각각 1개 이상 포함한 8~30자여야 합니다."
        )
        String password,
        @NotBlank
        String nickname
) {
}
