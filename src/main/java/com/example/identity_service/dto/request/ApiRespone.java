package com.example.identity_service.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Nói là không cần trả về những thuộc tính null
public class ApiRespone<T> {
    private int code;
    private String message;
    private T result;
    

    
}
