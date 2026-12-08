package com.escapees.my_room.domain.friend.repository;

import com.escapees.my_room.domain.friend.entity.Friend;
import com.escapees.my_room.domain.friend.enums.FriendStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FriendRepository extends JpaRepository<Friend, Long> {

    Optional<Friend> findByFromUserIdAndToUserId(Long fromUserId, Long toUserId);

    @Query("select count(f) > 0 from Friend f " +
            "where (f.fromUserId = :a and f.toUserId = :b) or (f.fromUserId = :b and f.toUserId = :a)")
    boolean existsBetween(@Param("a") Long a, @Param("b") Long b);

    List<Friend> findByToUserIdAndStatus(Long userId, FriendStatus friendStatus);

    @Query("select f from Friend f where f.status = :status " +
            "and (f.toUserId = :userId or f.fromUserId = :userId)")
    List<Friend> findAllByUserIdAndStatus(@Param("userId") Long userId,
                                          @Param("status") FriendStatus friendStatus);

    List<Friend> findByFromUserIdAndStatus(Long fromUserId, FriendStatus status);
}
