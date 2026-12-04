package com.escapees.my_room.domain.store.repository;

import com.escapees.my_room.domain.store.entity.Store;
import com.escapees.my_room.domain.store.enums.StoreStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<Store, Long> {
    List<Store> findByStatus(StoreStatus status);

    Optional<Store> findByStoreIdAndStatus(Long storeId, StoreStatus status);
}
