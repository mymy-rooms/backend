package com.escapees.my_room.domain.friend.service;

import com.escapees.my_room.domain.friend.dto.FriendRequest;
import com.escapees.my_room.domain.friend.dto.FriendResponse;
import com.escapees.my_room.domain.friend.entity.Friend;
import com.escapees.my_room.domain.friend.enums.FriendStatus;
import com.escapees.my_room.domain.friend.repository.FriendRepository;
import com.escapees.my_room.domain.user.entity.User;
import com.escapees.my_room.domain.user.repository.UserRepository;
import com.escapees.my_room.global.exception.BusinessException;
import com.escapees.my_room.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FriendService {

    private final FriendRepository friendRepository;
    private final UserRepository userRepository;

    @Transactional
    public void request(Long userId, FriendRequest request) {
        Long toUserId = request.toUserId();
        if (userId.equals(toUserId)) throw new BusinessException(ErrorCode.FRIEND_NOT_SELF);
        if (!userRepository.existsById(toUserId)) throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        Optional<Friend> reverse = friendRepository.findByFromUserIdAndToUserId(toUserId, userId);
        if (reverse.isPresent()) {
            Friend friend = reverse.get();
            if (friend.getStatus() == FriendStatus.PENDING) {
                friend.accept();
                return;
            }
            throw new BusinessException(ErrorCode.ALREADY_FRIEND);
        }
        if (friendRepository.existsBetween(userId, toUserId)) throw new BusinessException(ErrorCode.ALREADY_FRIEND);
        friendRepository.save(Friend.request(userId, toUserId));
    }

    public List<FriendResponse> getRequests(Long userId) {
        List<Friend> requests = friendRepository.findByToUserIdAndStatus(userId, FriendStatus.PENDING);
        return toResponses(requests, userId);
    }

    @Transactional
    public void accept(Long userId, Long friendId) {
        Friend friend = findFriend(friendId);
        if (!friend.getToUserId().equals(userId) || friend.getStatus() != FriendStatus.PENDING) throw new BusinessException(ErrorCode.FRIEND_NOT_FOUND);
        friend.accept();
    }

    public List<FriendResponse> getFriends(Long userId) {
        List<Friend> friends = friendRepository.findAllByUserIdAndStatus(userId, FriendStatus.ACCEPTED);
        return toResponses(friends, userId);
    }

    @Transactional
    public void delete(Long userId, Long friendId) {
        Friend friend = findFriend(friendId);
        boolean isConnected = friend.getFromUserId().equals(userId) || friend.getToUserId().equals(userId);
        if (!isConnected) throw new BusinessException(ErrorCode.FRIEND_NOT_FOUND);
        friendRepository.delete(friend);
    }

    private Friend findFriend(Long friendId) {
        return friendRepository.findById(friendId)
                .orElseThrow(() -> new BusinessException(ErrorCode.FRIEND_NOT_FOUND));
    }

    private List<FriendResponse> toResponses(List<Friend> friends, Long userId) {
        Map<Long, Long> map = new HashMap<>();
        for (Friend f: friends) {
            Long other = f.getFromUserId().equals(userId) ? f.getToUserId() : f.getFromUserId();
            map.put(f.getFriendId(), other);
        }
        Map<Long, User> users = userRepository.findAllById(map.values()).stream()
                .collect(Collectors.toMap(User::getUserId, Function.identity()));
        List<FriendResponse> responses = new ArrayList<>();
        for (Friend f: friends) {
            User other = users.get(map.get(f.getFriendId()));
            if (other == null) continue;
            responses.add(FriendResponse.of(f, other));
        }
        return responses;
    }
}
