package com.example.school.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

import lombok.Data;

@Entity
@Data
@Table(name="course")
public class Course extends Audit<String>{
  @Id
  @SequenceGenerator(name = "courseId_seq", sequenceName = "courseId_seq", initialValue = 1, allocationSize = 1)
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "courseId_seq")
  private Long id;
  
  private String courseName;

  private String department;

  
  // @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
  // private List<Enrolment> enrolment;

  //  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
  //   private List<Enrolment> enrolments = new ArrayList<>();

  @ManyToMany(mappedBy = "courses")
  private List<Student> students;
}
