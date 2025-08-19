package com.example.school.dto;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class RoleResponse {
    private String roleName;
    private int status;
}

