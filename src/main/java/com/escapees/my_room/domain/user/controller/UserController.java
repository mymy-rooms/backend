package com.escapees.my_room.domain.user.controller;

import com.escapees.my_room.domain.user.dto.*;
import com.escapees.my_room.domain.user.service.UserService;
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
@RequestMapping("/api/v1/users")
@Tag(name = "유저")
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    @Operation(summary = "회원가입")
    public ResponseEntity<ApiResponse<SignUpResponse>> signup(@Valid @RequestBody SignUpRequest request) {
        SignUpResponse response = userService.signUp(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @PostMapping("/login")
    @Operation(summary = "로그인")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/reissue")
    @Operation(summary = "토큰 재발급")
    public ResponseEntity<ApiResponse<LoginResponse>> reissue(@RequestHeader("Authorization") String refreshToken) {
        String token = refreshToken.replace("Bearer ", "");
        LoginResponse response = userService.reissue(token);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "닉네임으로 유저 검색")
    public ResponseEntity<ApiResponse<List<UserSearchResponse>>> searchByNickname(@UserId Long userId,
                                                                                 @RequestParam String nickname) {
        List<UserSearchResponse> response = userService.searchByNickname(userId, nickname);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/me")
    @Operation(summary = "내 정보")
    public ResponseEntity<ApiResponse<MeResponse>> me(@UserId Long userId) {
        MeResponse response = userService.getMe(userId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/me/settings")
    @Operation(summary = "내 설정 변경")
    public ResponseEntity<Void> updateSettings(@UserId Long userId,
                                               @Valid @RequestBody UserSettingRequest request) {
        userService.updateSettings(userId, request);
        return ResponseEntity.noContent().build();
    }
}
