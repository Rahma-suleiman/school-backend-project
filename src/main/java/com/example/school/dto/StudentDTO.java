package com.example.school.dto;

import java.util.List;

import lombok.Data;

@Data
public class StudentDTO {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String password;

    private Integer age;

    private List<BookDTO> books;
    
    private StudentIdCardDTO studentIdCard;
    
    private List<Long> courseIds; // List of course IDs


    
}
