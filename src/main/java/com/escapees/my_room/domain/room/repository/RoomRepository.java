package com.escapees.my_room.domain.room.repository;

import com.escapees.my_room.domain.room.entity.Room;
import com.escapees.my_room.domain.room.enums.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByStatus(RoomStatus status);

    Optional<Room> findByRoomIdAndStatus(Long roomId, RoomStatus status);
}
