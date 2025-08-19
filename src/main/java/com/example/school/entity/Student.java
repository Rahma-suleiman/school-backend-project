package com.example.school.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

import lombok.Data;

@Entity
@Data
@Table(name = "student")
public class Student extends Audit<String> {
    @Id
    @SequenceGenerator(
        name = "courseId_seq", 
        sequenceName = "courseId_seq",
        initialValue = 1, 
        allocationSize = 1
    )
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE, 
        generator ="courseId_seq"
    )

    private Long id;

    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private Integer age;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books;


    @OneToOne(mappedBy="student", cascade = CascadeType.ALL)
    private StudentIdCard studentIdCard;
    
    // @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    // private List<Enrolment> enrolment;

    //  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    // private List<Enrolment> enrolments = new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name="student_course",
        joinColumns = @JoinColumn (name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}
