package com.example.userauth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

public class RegisterRequest {
    
    @NotBlank(message = "Username є обов'язковим")
    private String username;
    
    @NotBlank(message = "Password є обов'язковим")
    private String password;
    
    @NotBlank(message = "Email є обов'язковим")
    @Email(message = "Email має бути валідним")
    private String email;
    
    @NotNull(message = "Birthday є обов'язковим")
    private LocalDate birthday;
    
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number має бути валідним")
    private String phoneNumber;

    public RegisterRequest() {}

    public RegisterRequest(String username, String password, String email, 
                          LocalDate birthday, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}