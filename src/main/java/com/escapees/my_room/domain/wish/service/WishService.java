package com.escapees.my_room.domain.wish.service;

import com.escapees.my_room.domain.wish.dto.FriendWishResponse;
import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomStatus;
import com.escapees.my_room.domain.room.repository.RoomRepository;
import com.escapees.my_room.domain.store.entity.Store;
import com.escapees.my_room.domain.store.repository.StoreRepository;
import com.escapees.my_room.domain.wish.dto.WishResponse;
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

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WishService {

    private final WishRepository wishRepository;
    private final RoomRepository roomRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public WishResponse create(Long userId, Long roomId) {
        Room room = findActiveRoom(roomId);
        String storeName = findStoreName(room.getStoreId());
        Wish wish = wishRepository.findByUserIdAndRoomId(userId, roomId)
                .orElseGet(() -> wishRepository.save(Wish.create(userId, roomId)));
        return WishResponse.of(wish, room.getRoomName(), storeName);
    }

    @Transactional
    public void delete(Long userId, Long roomId) {
        wishRepository.findByUserIdAndRoomId(userId, roomId)
                .ifPresent(wishRepository::delete);
    }

    @Transactional
    public void markDone(Long userId, Long wishId) {
        Wish wish = wishRepository.findByUserIdAndWishId(userId, wishId)
                .orElseThrow(() -> new BusinessException(ErrorCode.WISH_NOT_FOUND));
        wish.markDone();
    }

    public List<WishResponse> getMyWishes(Long userId) {
        List<WishResponse> responses = new ArrayList<>();
        for (Wish wish: wishRepository.findByUserId(userId)) {
            Optional<Room> room = roomRepository.findById(wish.getRoomId());
            if (room.isEmpty()) continue;
            String storeName = findStoreName(room.get().getStoreId());
            responses.add(WishResponse.of(wish, room.get().getRoomName(), storeName));
        }
        return responses;
    }

    private Room findActiveRoom(Long roomId) {
        return roomRepository.findByRoomIdAndStatus(roomId, RoomStatus.ACTIVE)
                .orElseThrow(() -> new BusinessException(ErrorCode.ROOM_NOT_FOUND));
    }

    private String findStoreName(Long storeId) {
        return storeRepository.findById(storeId)
                .map(Store::getStoreName)
                .orElseThrow(() -> new BusinessException(ErrorCode.STORE_NOT_FOUND));
    }

    public List<FriendWishResponse> getWishesOf(Long userId) {
        List<FriendWishResponse> responses = new ArrayList<>();
        for (Wish wish: wishRepository.findByUserId(userId)) {
            Optional<Room> room = roomRepository.findByRoomIdAndStatus(wish.getRoomId(), RoomStatus.ACTIVE);
            if (room.isEmpty()) continue;
            String storeName = findStoreName(room.get().getStoreId());
            responses.add(new FriendWishResponse(
                    room.get().getRoomId(),
                    room.get().getRoomName(),
                    storeName,
                    wish.isDone()
            ));
        }
        return responses;
    }
}