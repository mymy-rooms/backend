package com.escapees.my_room.domain.wish.controller;

import com.escapees.my_room.domain.wish.dto.WishResponse;
import com.escapees.my_room.domain.wish.service.WishService;
import com.escapees.my_room.global.common.ApiResponse;
import com.escapees.my_room.global.jwt.UserId;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@Tag(name = "위시")
public class WishController {

    private final WishService wishService;

    @PostMapping("/rooms/{roomId}/wish")
    @Operation(summary = "위시 추가")
    public ResponseEntity<ApiResponse<WishResponse>> create(
            @UserId Long userId,
            @PathVariable Long roomId) {
        WishResponse response = wishService.create(userId, roomId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @DeleteMapping("/rooms/{roomId}/wish")
    @Operation(summary = "위시 삭제")
    public ResponseEntity<Void> delete(
            @UserId Long userId,
            @PathVariable Long roomId) {
        wishService.delete(userId, roomId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/wishes")
    @Operation(summary = "위시 목록 조회")
    public ResponseEntity<ApiResponse<List<WishResponse>>> getWishes(@UserId Long userId) {
        List<WishResponse> responses = wishService.getMyWishes(userId);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @PatchMapping("/wishes/{wishId}")
    @Operation(summary = "위시 완료")
    public ResponseEntity<Void> markDone(
            @UserId Long userId,
            @PathVariable Long wishId) {
        wishService.markDone(userId, wishId);
        return ResponseEntity.noContent().build();
    }
}