package com.example.school.dto;


import lombok.Data;

@Data
public class UserResponse {
    private int userId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String phoneNumber;
    private String email;
    private Long roleId;
    private String username;
    private String password;
}

