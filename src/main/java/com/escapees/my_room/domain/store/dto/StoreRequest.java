package com.escapees.my_room.domain.store.dto;

import jakarta.validation.constraints.NotNull;

public record StoreRequest(
        @NotNull String storeName,
        String location
) {
}
