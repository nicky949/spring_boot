package com.example.identity_service.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.identity_service.dto.respone.ApiRespone;

@ControllerAdvice
public class GobalException {

    @ExceptionHandler(value = RuntimeException.class)
    ResponseEntity<ApiRespone> handlingRunTimeException(RuntimeException exception) {
        ApiRespone apiRespone = new ApiRespone<>();

        apiRespone.setCode(1001);
        apiRespone.setMessage(exception.getMessage());
        return ResponseEntity.badRequest().body(apiRespone);
    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiRespone> handlingAppException(AppException appException) {
        ErrorCode errorCode = appException.getErrorCode();
        ApiRespone apiRespone = new ApiRespone<>();

        apiRespone.setCode(errorCode.getCode());
        apiRespone.setMessage(errorCode.getMessage());
        return ResponseEntity.status(errorCode.getHttpStatus()).body(apiRespone);
    }

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<ApiRespone> handlingException(Exception exception) {

        ApiRespone apiRespone = new ApiRespone<>();

        apiRespone.setCode(ErrorCode.UNCATEGOIZED_EXCEPTION.getCode());
        apiRespone.setMessage(ErrorCode.UNCATEGOIZED_EXCEPTION.getMessage());
        return ResponseEntity.badRequest().body(apiRespone);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiRespone> handlingMethodArgumentNotValidException(
            MethodArgumentNotValidException methodArgumentNotValidException) {
        String enumKey = methodArgumentNotValidException.getFieldError().getDefaultMessage();
        ErrorCode errorCode = ErrorCode.INVALID_KEY;
        try {
            errorCode = ErrorCode.valueOf(enumKey);
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }

        ApiRespone apiRespone = new ApiRespone<>();

        apiRespone.setCode(errorCode.getCode());
        apiRespone.setMessage(errorCode.getMessage());
        return ResponseEntity.badRequest().body(apiRespone);
    }

    @ExceptionHandler(value = AccessDeniedException.class)
    ResponseEntity<ApiRespone> handlinAccessDeniedException(AccessDeniedException acessDeniedException) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        return ResponseEntity.status(errorCode.getHttpStatus()).body(
                ApiRespone.builder()
                        .code(errorCode.getCode())
                        .message(errorCode.getMessage())

                        .build());
    }

}
