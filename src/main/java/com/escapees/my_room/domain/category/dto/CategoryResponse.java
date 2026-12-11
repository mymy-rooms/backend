package com.escapees.my_room.domain.category.dto;

import com.escapees.my_room.domain.category.entity.Category;

public record CategoryResponse(
        Long categoryId,
        String name
) {
    public static CategoryResponse from(Category category) {
        return new CategoryResponse(
                category.getCategoryId(),
                category.getName()
        );
    }
}
