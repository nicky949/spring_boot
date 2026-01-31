package com.example.identity_service.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.identity_service.Exception.ErrorCode;
import com.example.identity_service.Service.AuthenticationService;
import com.example.identity_service.dto.request.AuthenticationRequest;
import com.example.identity_service.dto.request.IntrospectRequest;
import com.example.identity_service.dto.respone.ApiRespone;
import com.example.identity_service.dto.respone.AuthenticationRespone;
import com.example.identity_service.dto.respone.IntrospecRespone;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.KeyLengthException;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.lang.module.ModuleDescriptor.Builder;
import java.text.ParseException;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {

    AuthenticationService authenticationService;

    @PostMapping("/token")
    public ApiRespone<AuthenticationRespone> authenticate(@RequestBody AuthenticationRequest request)
            throws KeyLengthException, JOSEException {
        // TODO: process POST request
        AuthenticationRespone result = authenticationService.authenticate(request);

        AuthenticationRespone authResp = AuthenticationRespone.builder()
                .token(result.getToken())
                .authenticated(true)
                .build();

        ApiRespone<AuthenticationRespone> apiRespone = ApiRespone.<AuthenticationRespone>builder()
                .code(ErrorCode.SIGNIN_SUCCESS.getCode())
                .message(ErrorCode.SIGNIN_SUCCESS.getMessage())
                .result(authResp)
                .build();

        return apiRespone;
    }

    @PostMapping("/introspect")
    public ApiRespone<IntrospecRespone> postMethodName(@RequestBody IntrospectRequest request) throws JOSEException, ParseException {
        var result= authenticationService.introspect(request);
        
        return ApiRespone.<IntrospecRespone>builder()
            .result(result)
        .build();
       
    }

}
