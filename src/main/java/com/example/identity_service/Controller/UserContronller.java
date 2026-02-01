package com.example.identity_service.Controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.identity_service.Entity.User;
import com.example.identity_service.Exception.ErrorCode;
import com.example.identity_service.Service.UserService;
import com.example.identity_service.dto.request.UserCreationRequest;
import com.example.identity_service.dto.request.UserUpdateRequest;
import com.example.identity_service.dto.respone.ApiRespone;
import com.example.identity_service.dto.respone.UserRespone;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@Slf4j
public class UserContronller {
    private UserService service;

    public UserContronller(UserService service) {
        this.service = service;
    }

    @PostMapping("/users")
    public ApiRespone<UserRespone> createUser(@RequestBody @Valid UserCreationRequest request) throws Exception {
        ApiRespone apiRespone = new ApiRespone<>();
        apiRespone.setCode(ErrorCode.CREATEUSER_SUCCESS.getCode());
        apiRespone.setMessage(ErrorCode.CREATEUSER_SUCCESS.getMessage());
        apiRespone.setResult(service.createRequest(request));

        return apiRespone;
    }

    @GetMapping("/users")
    public ResponseEntity<ApiRespone> getUsers() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        log.info("Username: {}", authentication.getName());
        authentication.getAuthorities().forEach(grateAuthority -> log.info(grateAuthority.getAuthority()));

        List<UserRespone> listUser = service.getUsers();

        ApiRespone apiRespone = new ApiRespone<>().builder()
                .code(ErrorCode.GET_ALL_USER_SUCCESS.getCode())
                .message(ErrorCode.GET_ALL_USER_SUCCESS.getMessage())
                .result(listUser)
                .build();
        return ResponseEntity.ok(apiRespone);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserRespone> getUser(@PathVariable("id") String param) {
        return ResponseEntity.ok(service.getUser(param));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserRespone> updateUser(@PathVariable("id") String id,
            @RequestBody UserUpdateRequest request) { // TODO:
        // request
        return ResponseEntity.ok(service.updateUser(id, request));
    }

    @DeleteMapping("users/{id}")
    public ResponseEntity<Void> deteleUser(@PathVariable("id") String id) {
        service.deteleUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/myInfo")
    public ApiRespone<UserRespone> getMyInfo() {
        ApiRespone apiRespone = new ApiRespone<>().builder()
                .result(service.getMyInfo())
                .build();
        return apiRespone;
    }

}
