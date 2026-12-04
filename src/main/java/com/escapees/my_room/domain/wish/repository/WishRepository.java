package com.escapees.my_room.domain.wish.repository;

import com.escapees.my_room.domain.wish.entity.Wish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishRepository extends JpaRepository<Wish, Long> {
    boolean existsByUserIdAndRoomId(Long userId, Long roomId);

    Optional<Wish> findByUserIdAndRoomId(Long userId, Long roomId);

    List<Wish> findByUserId(Long userId);

    Optional<Wish> findByUserIdAndWishId(Long userId, Long wishId);
}
