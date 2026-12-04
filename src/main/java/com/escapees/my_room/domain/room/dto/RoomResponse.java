package com.escapees.my_room.domain.room.dto;

import com.escapees.my_room.domain.category.entity.Category;
import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomCategory;

import java.util.List;

public record RoomResponse(
        Long roomId,
        Long storeId,
        String storeName,
        String roomName,
        List<CategoryResponse> categories,
        boolean wished
) {
    public static RoomResponse of(String storeName, Room room, List<Category> categories, boolean wished) {
        return new RoomResponse(
                room.getRoomId(),
                room.getStoreId(),
                storeName,
                room.getRoomName(),
                categories.stream().map(CategoryResponse::from).toList(),
                wished
        );
    }
}
