package com.escapees.my_room.domain.room.service;

import com.escapees.my_room.domain.room.dto.RoomRequest;
import com.escapees.my_room.domain.room.dto.RoomResponse;
import com.escapees.my_room.domain.room.dto.RoomUpdateRequest;
import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomStatus;
import com.escapees.my_room.domain.room.repository.RoomRepository;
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
public class RoomService {

    private final RoomRepository roomRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public RoomResponse create(RoomRequest request) {
        String storeName = findStore(request.storeId()).getStoreName();
        Room room = Room.create(request.storeId(), request.roomName(), request.categories());
        return RoomResponse.of(storeName, roomRepository.save(room));
    }

    // TODO: 필터링, 매장 한 번에 조회
    public List<RoomResponse> getRooms() {
        List<Room> rooms = roomRepository.findByStatus(RoomStatus.ACTIVE);
        return rooms.stream()
                .flatMap(room -> storeRepository.findByStoreIdAndStatus(room.getStoreId(), StoreStatus.ACTIVE)
                .stream().map(store -> RoomResponse.of(store.getStoreName(), room))).toList();
    }

    public RoomResponse getRoomDetail(Long roomId) {
        Room room = findActiveRoom(roomId);
        return RoomResponse.of(findStore(room.getStoreId()).getStoreName(), room);
    }

    @Transactional
    public void update(Long roomId, RoomUpdateRequest request) {
        Room room = findRoom(roomId);
        room.update(request.roomName(), request.categories(), request.status());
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
}
