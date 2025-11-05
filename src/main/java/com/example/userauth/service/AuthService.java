package com.example.userauth.service;

import com.example.userauth.dto.LoginRequest;
import com.example.userauth.dto.RegisterRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    public Map<String, Object> registerUser(RegisterRequest request) {
        System.out.println("Реєстрація");
        System.out.println("Username: " + request.getUsername());
        System.out.println("Email: " + request.getEmail());
        System.out.println("Birthday: " + request.getBirthday());
        System.out.println("Phone Number: " + (request.getPhoneNumber() != null ? 
            request.getPhoneNumber() : "не вказано"));
        
        if (request.getBirthday() != null) {
            int age = Period.between(request.getBirthday(), LocalDate.now()).getYears();
            System.out.println("Вік користувача: " + age);
            
            if (age < 13) {
                System.out.println("Помилка: користувач ще замалий");
                throw new IllegalArgumentException("Користувач має мати хоча б 13 років");
            }
        }
        
        if (request.getPassword().length() < 6) {
            System.out.println("Помилка: Пароль занадто короткий");
            throw new IllegalArgumentException("Пароль має містити мінімум 6 символів");
        }
        
        System.out.println("Реєстрація успішна");
        
        Map<String, Object> mockData = new HashMap<>();
        mockData.put("userId", 12345);
        mockData.put("username", request.getUsername());
        mockData.put("email", request.getEmail());
        mockData.put("registeredAt", LocalDate.now().toString());
        
        return mockData;
    }

    public Map<String, Object> loginUser(LoginRequest request) {
        System.out.println("Авторизація");
        System.out.println("Username: " + request.getUsername());
        System.out.println("Спроба авторизації...");
        
        if (request.getPassword().length() < 6) {
            System.out.println("Помилка: Пароль занадто короткий");
            throw new IllegalArgumentException("Пароль має містити мінімум 6 символів");
        }
        
        System.out.println("Авторизація успішна");
        
        Map<String, Object> mockData = new HashMap<>();
        mockData.put("userId", 12345);
        mockData.put("username", request.getUsername());
        mockData.put("token", "mock-jwt-token-" + System.currentTimeMillis());
        mockData.put("loginAt", LocalDate.now().toString());
        
        return mockData;
    }
}