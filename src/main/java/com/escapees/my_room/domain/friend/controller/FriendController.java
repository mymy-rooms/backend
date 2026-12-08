package com.escapees.my_room.domain.friend.controller;

import com.escapees.my_room.domain.friend.dto.FriendDetailResponse;
import com.escapees.my_room.domain.friend.dto.FriendRequest;
import com.escapees.my_room.domain.friend.dto.FriendRequestResponse;
import com.escapees.my_room.domain.friend.dto.FriendResponse;
import com.escapees.my_room.domain.friend.entity.Friend;
import com.escapees.my_room.domain.friend.service.FriendService;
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
@RequestMapping("/api/v1/friends")
@Tag(name = "친구")
public class FriendController {

    private final FriendService friendService;

    @PostMapping("/requests")
    @Operation(summary = "친구 신청")
    public ResponseEntity<ApiResponse<FriendRequestResponse>> request(@UserId Long userId,
                                                                      @Valid @RequestBody FriendRequest request) {
        FriendRequestResponse response = friendService.request(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping("/requests/received")
    @Operation(summary = "받은 친구 신청 목록")
    public ResponseEntity<ApiResponse<List<FriendResponse>>> getRequests(@UserId Long userId) {
        List<FriendResponse> responses = friendService.getRequests(userId);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/requests/sent")
    @Operation(summary = "보낸 친구 신청 목록")
    public ResponseEntity<ApiResponse<List<FriendResponse>>> getSentRequests(@UserId Long userId) {
        List<FriendResponse> responses = friendService.getSentRequests(userId);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @PatchMapping("/requests/{friendId}/accept")
    @Operation(summary = "친구 신청 수락")
    public ResponseEntity<Void> accept(@UserId Long userId, @PathVariable Long friendId) {
        friendService.accept(userId, friendId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(summary = "친구 목록")
    public ResponseEntity<ApiResponse<List<FriendResponse>>> getFriends(@UserId Long userId) {
        List<FriendResponse> responses = friendService.getFriends(userId);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @DeleteMapping("/{friendId}")
    @Operation(summary = "친구 삭제 / 신청 거절 / 신청 취소")
    public ResponseEntity<Void> deleteFriend(@UserId Long userId,
                                             @PathVariable Long friendId) {
        friendService.delete(userId, friendId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{friendId}")
    @Operation(summary = "친구 상세 조회 (닉네임, 친구의 위시 목록)")
    public ResponseEntity<ApiResponse<FriendDetailResponse>> getFriendDetail(
            @UserId Long userId,
            @PathVariable Long friendId
    ) {
        return ResponseEntity.ok(ApiResponse.success(friendService.getFriendDetail(userId, friendId)));
    }
}
