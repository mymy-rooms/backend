package com.escapees.my_room.domain.store.dto;

import jakarta.validation.constraints.NotBlank;

public record StoreRequest(
        @NotBlank String storeName,
        String location
) {
}
