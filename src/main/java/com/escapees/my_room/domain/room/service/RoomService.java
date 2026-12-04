package com.escapees.my_room.domain.room.service;

import com.escapees.my_room.domain.category.entity.Category;
import com.escapees.my_room.domain.category.repository.CategoryRepository;
import com.escapees.my_room.domain.room.dto.RoomRequest;
import com.escapees.my_room.domain.room.dto.RoomResponse;
import com.escapees.my_room.domain.room.dto.RoomUpdateRequest;
import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.entity.RoomCategory;
import com.escapees.my_room.domain.room.enums.RoomStatus;
import com.escapees.my_room.domain.room.repository.RoomCategoryRepository;
import com.escapees.my_room.domain.room.repository.RoomRepository;
import com.escapees.my_room.domain.store.entity.Store;
import com.escapees.my_room.domain.store.enums.StoreStatus;
import com.escapees.my_room.domain.store.repository.StoreRepository;
import com.escapees.my_room.domain.wish.entity.Wish;
import com.escapees.my_room.domain.wish.repository.WishRepository;
import com.escapees.my_room.global.exception.BusinessException;
import com.escapees.my_room.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoomService {

    private final RoomRepository roomRepository;
    private final StoreRepository storeRepository;
    private final CategoryRepository categoryRepository;
    private final RoomCategoryRepository roomCategoryRepository;
    private final WishRepository wishRepository;

    @Transactional
    public RoomResponse create(RoomRequest request) {
        String storeName = findStore(request.storeId()).getStoreName();
        List<Category> categories = findCategories(request.categoryIds());
        Room room = roomRepository.save(Room.create(request.storeId(), request.roomName()));
        saveCategory(room.getRoomId(), categories);
        return RoomResponse.of(storeName, room, categories, false);
    }

    // TODO: 필터링, 매장 한 번에 조회
    public List<RoomResponse> getRooms(Long userId) {
        Set<Long> wishedRoomIds = wishRepository.findByUserId(userId)
                .stream().map(Wish::getRoomId)
                .collect(Collectors.toSet());
        List<Room> rooms = roomRepository.findByStatus(RoomStatus.ACTIVE);
        List<RoomResponse> responses = new ArrayList<>();
        for (Room room: rooms) {
            Optional<Store> store = storeRepository.findByStoreIdAndStatus(room.getStoreId(), StoreStatus.ACTIVE);
            if (store.isEmpty()) continue;
            List<Category> categories = findCategoryByRoomId(room.getRoomId());
            boolean wished = wishedRoomIds.contains(room.getRoomId());
            responses.add(RoomResponse.of(store.get().getStoreName(), room, categories, wished));
        }
        return responses;
    }

    public RoomResponse getRoomDetail(Long userId, Long roomId) {
        Room room = findActiveRoom(roomId);
        String storeName = findStore(room.getStoreId()).getStoreName();
        boolean wished = wishRepository.existsByUserIdAndRoomId(userId, roomId);
        return RoomResponse.of(storeName, room, findCategoryByRoomId(roomId), wished);
    }

    @Transactional
    public void update(Long roomId, RoomUpdateRequest request) {
        Room room = findRoom(roomId);
        room.update(request.roomName(), request.status());
        if (request.categoryIds() != null) {
            List<Category> categories = findCategories(request.categoryIds());
            roomCategoryRepository.deleteByRoomId(roomId);
            roomCategoryRepository.flush();
            saveCategory(roomId, categories);
        }
    }

    private Room findActiveRoom(Long roomId) {
        return roomRepository.findByRoomIdAndStatus(roomId, RoomStatus.ACTIVE)
                .orElseThrow(() -> new BusinessException(ErrorCode.ROOM_NOT_FOUND));
    }

    private Room findRoom(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new BusinessException(ErrorCode.ROOM_NOT_FOUND));
    }

    private Store findStore(Long storeId) {
        return storeRepository.findByStoreIdAndStatus(storeId, StoreStatus.ACTIVE)
                .orElseThrow(() -> new BusinessException(ErrorCode.STORE_NOT_FOUND));
    }

    private List<Category> findCategories(List<Long> categoryIds) {
        List<Long> ids = categoryIds.stream().distinct().toList();
        List<Category> categories = categoryRepository.findAllById(ids);
        if (categories.size() != ids.size()) throw new BusinessException(ErrorCode.CATEGORY_NOT_FOUND);
        return categories;
    }

    private List<Category> findCategoryByRoomId(Long roomId) {
        List<Long> categoryIds = roomCategoryRepository.findByRoomId(roomId)
                .stream().map(RoomCategory::getCategoryId)
                .toList();
        return categoryRepository.findAllById(categoryIds);
    }

    private void saveCategory(Long roomId, List<Category> categories) {
        List<RoomCategory> roomCategories = categories.stream()
                .map(category -> RoomCategory.create(roomId, category.getCategoryId()))
                .toList();
        roomCategoryRepository.saveAll(roomCategories);
    }
}
