package com.example.school.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.StudentIdCardDTO;
import com.example.school.entity.Student;
import com.example.school.entity.StudentIdCard;
import com.example.school.repository.StudentIdCardRepository;
import com.example.school.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentIdCardService {

    @Autowired
    private StudentIdCardRepository studentIdCardRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ModelMapper modelMapper;

    public StudentIdCardDTO createIdCard(StudentIdCardDTO studentIdCardDTO) {
        // Convert StudentIdCardDTO to StudentIdCard entity
        StudentIdCard studentIdCard = modelMapper.map(studentIdCardDTO, StudentIdCard.class);

        // Set the student reference (student must exist)
        studentRepository.findById(studentIdCardDTO.getStudentId())
                .ifPresent(student -> studentIdCard.setStudent(student));
        // OR

        // Student student = studentRepository.findById(studentIdCardDTO.getStudentId())
        // .orElseThrow(() -> new IllegalStateException("Student not found"));

        // studentIdCard.setStudent(student);

        // Save the StudentIdCard entity
        StudentIdCard savedStudentIdCard = studentIdCardRepository.save(studentIdCard);

        // Return the saved StudentIdCard as a DTO
        return modelMapper.map(savedStudentIdCard, StudentIdCardDTO.class);
    }

    public List<StudentIdCardDTO> getAllIdCard() {
        List<StudentIdCard> cards = studentIdCardRepository.findAll();
        return cards.stream()
                .map(card -> modelMapper.map(card, StudentIdCardDTO.class))
                .collect(Collectors.toList());
    }

    // public StudentIdCardDTO updateCard(Long id, StudentIdCardDTO
    // studentIdCardDTO) {
    // // Find the existing StudentIdCard by id
    // StudentIdCard existingStudentIdCard = studentIdCardRepository.findById(id)
    // .orElseThrow(() -> new IllegalStateException("card not found"));

    // modelMapper.map(studentIdCardDTO, existingStudentIdCard);

    // Student student = studentRepository.findById(studentIdCardDTO.getStudentId())
    // .orElseThrow(() -> new IllegalStateException("student not found"));
    // existingStudentIdCard.setStudent(student);

    // StudentIdCard savedCard =
    // studentIdCardRepository.save(existingStudentIdCard);
    // return modelMapper.map(savedCard, StudentIdCardDTO.class);
    // }

    public StudentIdCardDTO updateCard(Long id, StudentIdCardDTO studentIdCardDTO) {
        // Find the existing StudentIdCard by id
        StudentIdCard existingStudentIdCard = studentIdCardRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Card not found with ID: " + id));

        // Map changes from StudentIdCardDTO to existing StudentIdCard entity
        modelMapper.map(studentIdCardDTO, existingStudentIdCard);

        // Find the Student by the studentId in the DTO
        if (studentIdCardDTO.getStudentId() != null) {
            Student student = studentRepository.findById(studentIdCardDTO.getStudentId())
                    .orElseThrow(() -> new IllegalStateException(
                            "Student not found with ID: " + studentIdCardDTO.getStudentId()));

            // Set the Student reference in the StudentIdCard entity
            existingStudentIdCard.setStudent(student);
        }

        // Save the updated StudentIdCard entity
        StudentIdCard updatedCard = studentIdCardRepository.save(existingStudentIdCard);

        // Return the updated StudentIdCard as a DTO
        return modelMapper.map(updatedCard, StudentIdCardDTO.class);
    }

}
