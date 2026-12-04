package com.escapees.my_room.domain.room.repository;

import com.escapees.my_room.domain.room.entity.RoomCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomCategoryRepository extends JpaRepository<RoomCategory, Long> {
    List<RoomCategory> findByRoomId(Long roomId);

    void deleteByRoomId(Long roomId);
}
