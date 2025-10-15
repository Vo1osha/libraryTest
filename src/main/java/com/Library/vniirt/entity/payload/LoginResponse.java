package com.Library.vniirt.entity.payload;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse
{
        String token;
        String type = "Bearer";
    private String fullName;  // Добавлено для Employee
    private String role;

    // Конструктор для всех полей (кроме type)
    public LoginResponse(String token, String fullName) {
        this.token = token;
        this.fullName = fullName;

    }
}
