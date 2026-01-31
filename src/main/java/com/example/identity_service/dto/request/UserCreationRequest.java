package com.example.identity_service.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreationRequest {
    @NotBlank(message = "USER_NOTNULL")
    private String username;
    @Size(min = 8, message = "PASSWORD_SIZE")
    private String password;
    private String fistName;
    private String lastName;
    private LocalDate dob;

    

}
