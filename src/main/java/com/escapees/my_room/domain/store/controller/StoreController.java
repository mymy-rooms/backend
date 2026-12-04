package com.escapees.my_room.domain.store.controller;

import com.escapees.my_room.domain.store.dto.StoreRequest;
import com.escapees.my_room.domain.store.dto.StoreResponse;
import com.escapees.my_room.domain.store.service.StoreService;
import com.escapees.my_room.global.common.ApiResponse;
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
@RequestMapping("/api/v1/stores")
@Tag(name = "매장")
public class StoreController {

    private final StoreService storeService;

    @PostMapping
    @Operation(description = "매장 등록")
    public ResponseEntity<ApiResponse<StoreResponse>> create(@Valid @RequestBody StoreRequest request) {
        StoreResponse response = storeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(description = "활성화된 매장 목록 조회")
    public ResponseEntity<ApiResponse<List<StoreResponse>>> getStores() {
        List<StoreResponse> responses = storeService.getStores();
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/{storeId}")
    @Operation(description = "활성화된 매장 상세 조회")
    public ResponseEntity<ApiResponse<StoreResponse>> getStoreDetail(@PathVariable Long storeId) {
        StoreResponse response = storeService.getStoreDetail(storeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
