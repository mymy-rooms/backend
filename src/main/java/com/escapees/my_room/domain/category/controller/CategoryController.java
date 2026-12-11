package com.escapees.my_room.domain.category.controller;

import com.escapees.my_room.domain.category.dto.CategoryResponse;
import com.escapees.my_room.domain.category.entity.Category;
import com.escapees.my_room.domain.category.service.CategoryService;
import com.escapees.my_room.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
@Tag(name = "카테고리")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    @Operation(summary = "조회")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getCategories() {
        List<CategoryResponse> responses = categoryService.getCategories();
        return ResponseEntity.ok(ApiResponse.success(responses));
    }
}
