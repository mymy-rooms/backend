package com.escapees.my_room.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E001", "서버 에러가 발생했습니다."),
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "E002", "잘못된 요청입니다."),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "E003", "인증이 필요합니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "E004", "접근이 거부되었습니다."),

    // USER
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U001", "사용자를 찾을 수 없습니다."),
    USERNAME_DUPLICATED(HttpStatus.CONFLICT, "U002", "중복되는 아이디입니다."),
    NICKNAME_DUPLICATED(HttpStatus.CONFLICT, "U003", "중복되는 닉네임입니다."),
    LOGIN_FAILED(HttpStatus.UNAUTHORIZED, "U004", "로그인에 실패했습니다."),

    // DIARY
    DIARY_NOT_FOUND(HttpStatus.NOT_FOUND, "D001", "기록을 찾을 수 없습니다."),
    INVALID_COMPANION(HttpStatus.BAD_REQUEST, "D002", "유효하지 않은 동행 친구입니다."),

    // ROOM
    ROOM_NOT_FOUND(HttpStatus.NOT_FOUND, "R001", "테마를 찾을 수 없습니다."),

    // STORE
    STORE_NOT_FOUND(HttpStatus.NOT_FOUND, "S001", "매장을 찾을 수 없습니다."),

    // CATEGORY
    CATEGORY_NOT_FOUND(HttpStatus.NOT_FOUND, "C001", "카테고리를 찾을 수 없습니다."),

    // WISH
    WISH_NOT_FOUND(HttpStatus.NOT_FOUND, "W001", "위시 내역을 찾을 수 없습니다."),

    // FRIEND
    FRIEND_NOT_SELF(HttpStatus.BAD_REQUEST, "F001", "자신에게 친구신청을 보낼 수 없습니다."),
    ALREADY_FRIEND(HttpStatus.BAD_REQUEST, "F002", "이미 친구이거나 신청 중입니다."),
    FRIEND_NOT_FOUND(HttpStatus.NOT_FOUND, "F003", "친구 관계를 찾을 수 없습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }
}
