package com.escapees.my_room.domain.room.controller;

import com.escapees.my_room.domain.room.dto.RoomRequest;
import com.escapees.my_room.domain.room.dto.RoomResponse;
import com.escapees.my_room.domain.room.dto.RoomUpdateRequest;
import com.escapees.my_room.domain.room.service.RoomService;
import com.escapees.my_room.global.common.ApiResponse;
import com.escapees.my_room.global.jwt.UserId;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rooms")
@Tag(name = "방, 테마")
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    @Operation(summary = "테마 생성")
    public ResponseEntity<ApiResponse<RoomResponse>> create(
            @Valid @RequestBody RoomRequest request
    ) {
        RoomResponse response = roomService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "활성화된 테마 조회")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getRooms(@UserId Long userId) {
        List<RoomResponse> responses = roomService.getRooms(userId);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/{roomId}")
    @Operation(summary = "테마 상세 조회")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomDetail(@UserId Long userId,
                                                                   @PathVariable Long roomId) {
        RoomResponse response = roomService.getRoomDetail(userId, roomId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{roomId}")
    @Operation(summary = "테마 정보 수정")
    public ResponseEntity<Void> update(
            @PathVariable Long roomId,
            @RequestBody RoomUpdateRequest request
    ) {
        roomService.update(roomId, request);
        return ResponseEntity.noContent().build();
    }
}
