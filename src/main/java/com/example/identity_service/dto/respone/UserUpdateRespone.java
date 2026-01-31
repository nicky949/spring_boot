package com.example.identity_service.dto.respone;

import java.time.LocalDate;

public class UserUpdateRespone {
    private String username;
    private String password;
    private String fistName;
    private String lastName;
    private LocalDate dob;

    
    public UserUpdateRespone(String username, String password, String fistName, String lastName, LocalDate dob) {
        this.username = username;
        this.password = password;
        this.fistName = fistName;
        this.lastName = lastName;
        this.dob = dob;
    }
    public UserUpdateRespone() {
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getFistName() {
        return fistName;
    }
    public void setFistName(String fistName) {
        this.fistName = fistName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public LocalDate getDob() {
        return dob;
    }
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    
}
