package com.escapees.my_room.domain.friend.entity;

import com.escapees.my_room.domain.friend.enums.FriendStatus;
import com.escapees.my_room.global.common.Timestamped;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Getter
@Builder(access = AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "friends",
        uniqueConstraints = @UniqueConstraint(columnNames = {"from_user_id", "to_user_id"}))
public class Friend extends Timestamped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long friendId;

    @Column(nullable = false)
    private Long fromUserId;

    @Column(nullable = false)
    private Long toUserId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FriendStatus status;

    public static Friend request(Long userId, Long toUserId) {
        return Friend.builder()
                .fromUserId(userId)
                .toUserId(toUserId)
                .status(FriendStatus.PENDING).build();
    }

    public void accept() {
        this.status = FriendStatus.ACCEPTED;
    }
}
