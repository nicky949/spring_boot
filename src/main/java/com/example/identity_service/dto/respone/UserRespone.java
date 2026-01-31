package com.example.identity_service.dto.respone;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRespone {
   

    
    private String username;

    private String password;
    private String fistName;
    private String lastName;
    private LocalDate dob;
    
}
