package com.escapees.my_room.domain.store.service;

import com.escapees.my_room.domain.store.dto.StoreRequest;
import com.escapees.my_room.domain.store.dto.StoreResponse;
import com.escapees.my_room.domain.store.entity.Store;
import com.escapees.my_room.domain.store.enums.StoreStatus;
import com.escapees.my_room.domain.store.repository.StoreRepository;
import com.escapees.my_room.global.exception.BusinessException;
import com.escapees.my_room.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StoreService {

    private final StoreRepository storeRepository;

    @Transactional
    public StoreResponse create(StoreRequest request) {
        Store store = Store.create(request.storeName(), request.location());
        return StoreResponse.from(storeRepository.save(store));
    }

    public List<StoreResponse> getStores() {
        List<Store> stores = storeRepository.findByStatus(StoreStatus.ACTIVE);
        return stores.stream().map(StoreResponse::from).toList();
    }

    public StoreResponse getStoreDetail(Long storeId) {
        Store store = storeRepository.findByStoreIdAndStatus(storeId, StoreStatus.ACTIVE)
                .orElseThrow(() -> new BusinessException(ErrorCode.STORE_NOT_FOUND));
        return StoreResponse.from(store);
    }
}
