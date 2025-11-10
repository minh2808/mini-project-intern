package com.mini.constant;

import org.springframework.http.HttpStatus;

public enum ResponseMessage {
    GET_USER_SUCCESS ("Lấy người dùng thành công" , HttpStatus.OK) ,
    CREATE_USER_SUCCESS("Tạo người dùng thành công", HttpStatus.CREATED),
    UPDATE_USER_SUCCESS("Cập nhật người dùng thành công", HttpStatus.OK),
    DELETE_USER_SUCCESS("Xóa người dùng thành công", HttpStatus.OK) ,

    CREATE_USER_FAIL ("Tạo người dùng không thành công"  , HttpStatus.BAD_REQUEST) ;

    private final String message;
    private final HttpStatus httpStatus;

    ResponseMessage(String message, HttpStatus httpStatus) {
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
