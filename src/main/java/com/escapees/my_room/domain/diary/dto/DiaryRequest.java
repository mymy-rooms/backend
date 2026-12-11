package com.escapees.my_room.domain.diary.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record DiaryRequest(
        @NotBlank @Size(max = 80) String roomName,
        @Size(max = 100) String storeName,
        @Valid @Size(max = 20) List<CompanionRequest> companions,
        @DecimalMin("0.0") @DecimalMax("5.0") Double score,
        @DecimalMin("0.0") @DecimalMax("5.0") Double scary,
        LocalDate playedAt,
        @Size(max = 2000) String memo
) {
}
