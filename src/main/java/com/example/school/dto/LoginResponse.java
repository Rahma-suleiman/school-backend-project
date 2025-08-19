package com.example.school.dto;


import lombok.Data;

@Data
public class LoginResponse {
    private String token;

    private long expiresIn;

    public String getToken() {
        return token;
    }
    private String username;
    private String roleName;
    private String address;
    private String middleName;
    private int userId;//badilisha hapa iwe integer mana ii ikiwa called ndio kunatokea maelewano kwasababu unavuta int lkn kuna string
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private boolean isActive;
}

