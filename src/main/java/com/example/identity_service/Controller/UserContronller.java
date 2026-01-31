package com.example.identity_service.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;
import org.springframework.http.ResponseEntity;

import com.example.identity_service.Entity.User;
import com.example.identity_service.Exception.ErrorCode;
import com.example.identity_service.Service.UserService;
import com.example.identity_service.dto.request.ApiRespone;
import com.example.identity_service.dto.request.UserCreationRequest;
import com.example.identity_service.dto.request.UserUpdateRequest;
import com.example.identity_service.dto.respone.UserRespone;
import com.example.identity_service.dto.respone.UserUpdateRespone;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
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
        ApiRespone apiRespone = new ApiRespone<>();
        List<User> listUser = service.getUsers();
        apiRespone.setCode(ErrorCode.GET_ALL_USER_SUCCESS.getCode());
        apiRespone.setMessage(ErrorCode.GET_ALL_USER_SUCCESS.getMessage());
        apiRespone.setResult(listUser);
        return ResponseEntity.ok(apiRespone);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserRespone> getUser(@PathVariable("id") String param) {
        return ResponseEntity.ok(service.getUser(param));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserRespone> updateUser(@PathVariable("id") String id, @RequestBody UserUpdateRequest request) { // TODO:
        // request
        return ResponseEntity.ok(service.updateUser(id, request));
    }

    @DeleteMapping("users/{id}")
    public ResponseEntity<Void> deteleUser(@PathVariable("id") String id) {
        service.deteleUser(id);
        return ResponseEntity.noContent().build();
    }
}
