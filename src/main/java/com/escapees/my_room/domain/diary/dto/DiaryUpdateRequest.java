package com.escapees.my_room.domain.diary.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public record DiaryUpdateRequest(
        @Pattern(regexp = ".*\\S.*", message = "테마 이름은 비어 있을 수 없습니다.")
        @Size(max = 80) String roomName,
        @Size(max = 100) String storeName,
        @Valid @Size(max = 20) List<@NotNull CompanionRequest> companions,
        @DecimalMin("0.0") @DecimalMax("5.0") Double score,
        @DecimalMin("0.0") @DecimalMax("5.0") Double scary,
        LocalDate playedAt,
        @Size(max = 2000) String memo
) {
}
