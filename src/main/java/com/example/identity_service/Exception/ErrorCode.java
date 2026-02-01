package com.example.identity_service.Exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public enum ErrorCode {
    USER_EXISTED(1001, "User đã tồn tại", HttpStatus.OK),
    UNCATEGOIZED_EXCEPTION(9999, "Lỗi chưa được xác định",HttpStatus.INTERNAL_SERVER_ERROR),
    USER_NOTNULL(1002, "username không được để chống", HttpStatus.BAD_REQUEST),
    PASSWORD_SIZE(1003, "password phải lớn hơn 8 kí tự",HttpStatus.BAD_REQUEST),
    INVALID_KEY(1004, "Ivalid message key",HttpStatus.BAD_GATEWAY),
    CREATEUSER_SUCCESS(200, "User đã được tạo thành công", HttpStatus.OK),
    GET_ALL_USER_SUCCESS(201, "Lấy tất cả User thành công", HttpStatus.OK),
    USER_NOT_EXIST(1004, "User này không tồn tại trong hệ thống", HttpStatus.NOT_FOUND),
    SIGNIN_SUCCESS(203, "Đăng nhập thành công",HttpStatus.OK),
    UNAUTHENTICATED(1005, "Đăng nhập không thành công",HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1007,"Bạn không có quyền truy cập", HttpStatus.FORBIDDEN)
    ;
    private int code;
    private String message;

    private HttpStatus httpStatus;

    
    private ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
 

    

}
