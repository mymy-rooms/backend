package com.escapees.my_room.domain.store.dto;

import com.escapees.my_room.domain.store.entity.Store;

public record StoreResponse(
        Long storeId,
        String storeName,
        String location
) {
    public static StoreResponse from(Store store) {
        return new StoreResponse(
                store.getStoreId(),
                store.getStoreName(),
                store.getLocation()
        );
    }
}
