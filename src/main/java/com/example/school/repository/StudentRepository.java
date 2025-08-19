package com.example.school.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.school.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    // @Query("SELECT s FROM Student s WHERE s.email=?1")
    // Optional<Student> findStudentByEmail(String email);

 
    
}




