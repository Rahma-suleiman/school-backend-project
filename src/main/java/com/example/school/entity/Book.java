package com.example.school.entity;

import jakarta.persistence.*;

// import jakarta.transaction.Transactional;
import lombok.Data;
// import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "book")
public class Book extends Audit<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookname;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;


  
}
