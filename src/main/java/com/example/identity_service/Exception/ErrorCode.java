package com.example.identity_service.Exception;

public enum ErrorCode {
    USER_EXISTED(1001, "User đã tồn tại"),
    UNCATEGOIZED_EXCEPTION(9999, "Lỗi chưa được xác định"),
    USER_NOTNULL(1002, "username không được để chống"),
    PASSWORD_SIZE(1003, "password phải lớn hơn 8 kí tự"),
    INVALID_KEY(1004, "Ivalid message key"),
    CREATEUSER_SUCCESS(200, "User đã được tạo thành công"),
    GET_ALL_USER_SUCCESS(201, "Lấy tất cả User thành công"),
    USER_NOT_EXIST(1004, "User này không tồn tại trong hệ thống"),
    SIGNIN_SUCCESS(203, "Đăng nhập thành công"),
    UNAUTHENTICATED(1005, "Đăng nhập không thành công")
    ;
    private int code;
    private String message;



    
    private ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    

}
