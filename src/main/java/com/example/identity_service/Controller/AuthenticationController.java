package com.example.identity_service.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.identity_service.Exception.ErrorCode;
import com.example.identity_service.Service.AuthenticationService;
import com.example.identity_service.dto.request.ApiRespone;
import com.example.identity_service.dto.request.AuthenticationRequest;
import com.example.identity_service.dto.respone.AuthenticationRespone;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {

    AuthenticationService authenticationService;

    @PostMapping("/log-in")
    public ApiRespone<AuthenticationRespone> authenticate(@RequestBody AuthenticationRequest request) {
        // TODO: process POST request
        boolean result = authenticationService.authenticate(request);
         
        AuthenticationRespone authResp = AuthenticationRespone.builder()
            .authenticated(result)
            .build();

        ApiRespone<AuthenticationRespone> apiRespone = ApiRespone.<AuthenticationRespone>builder()
            .code(ErrorCode.SIGNIN_SUCCESS.getCode())
            .message(ErrorCode.SIGNIN_SUCCESS.getMessage())
            .result(authResp)
        .build();

        

        return apiRespone;
    }

}
