package com.escapees.my_room.domain.user.service;

import com.escapees.my_room.domain.user.dto.*;
import com.escapees.my_room.domain.user.entity.User;
import com.escapees.my_room.domain.user.repository.UserRepository;
import com.escapees.my_room.global.exception.BusinessException;
import com.escapees.my_room.global.exception.ErrorCode;
import com.escapees.my_room.global.jwt.JwtProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Transactional
    public SignUpResponse signUp(SignUpRequest request) {
        String username = request.username().toLowerCase(Locale.ROOT);
        if (userRepository.existsByUsername(username)) throw new BusinessException(ErrorCode.USERNAME_DUPLICATED);
        if (userRepository.existsByNickname(request.nickname())) throw new BusinessException(ErrorCode.NICKNAME_DUPLICATED);
        User user = User.create(username, passwordEncoder.encode(request.password()), request.nickname());
        return SignUpResponse.from(userRepository.save(user));
    }

    public LoginResponse login(LoginRequest request) {
        String username = request.username().toLowerCase(Locale.ROOT);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException(ErrorCode.LOGIN_FAILED));
        if (!passwordEncoder.matches(request.password(), user.getPassword())) throw new BusinessException(ErrorCode.LOGIN_FAILED);
        return new LoginResponse(jwtProvider.createToken(user.getUserId()));
    }


    public LoginResponse reissue(String token) {
        return null;
    }

    public List<UserSearchResponse> searchByNickname(Long userId, String nickname) {
        return userRepository.findByNicknameContaining(nickname).stream()
                .filter(u -> !u.getUserId().equals(userId))
                .limit(20)
                .map(UserSearchResponse::from)
                .toList();
    }

    public MeResponse getMe(Long userId) {
        return userRepository.findById(userId)
                .map(MeResponse::from)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
    }

    @Transactional
    public void updateSettings(Long userId, @Valid UserSettingRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        user.changeWishPublic(request.wishPublic());
    }
}
