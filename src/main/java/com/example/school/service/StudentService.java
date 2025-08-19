package com.example.school.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.StudentDTO;
import com.example.school.entity.Book;
import com.example.school.entity.Course;
import com.example.school.entity.Student;
import com.example.school.repository.CourseRepository;
import com.example.school.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModelMapper modelMapper;
    // @Autowired
    // private PasswordEncoder passwordEncoder;

    public StudentDTO createStudent(StudentDTO studentDTO) {
        // This method converts StudentDTO into a Student entity to save it to the
        // database,

        // Use ModelMapper to automatically map fields from StudentDTO to Student entity
        Student student = modelMapper.map(studentDTO, Student.class);

        // // Encode the student's password before saving
        // student.setPassword(passwordEncoder.encode(studentDTO.getPassword()));

        // Get the courses from the courseIds and set them to the student
        List<Course> courses = courseRepository.findAllById(studentDTO.getCourseIds());
        student.setCourses(courses);

        student.getStudentIdCard().setStudent(student); // Set the Student reference in StudentIdCard
        student.getBooks().forEach(book -> book.setStudent(student)); // Set the Student reference in Books

        // Save the student entity to the database
        Student savedStudent = studentRepository.save(student);

        // After the student has been saved, map the saved Student entity back into
        // StudentDTO // return modelMapper.map(savedStudent, StudentDTO.class);

        return modelMapper.map(savedStudent, StudentDTO.class);
    }
    // public StudentDTO createStudent(StudentDTO studentDTO) {
    // // Convert StudentDTO to Student entity using ModelMapper
    // Student student = modelMapper.map(studentDTO, Student.class);

    // // Fetch the courses from the course repository based on the course IDs
    // provided
    // if (studentDTO.getCourseIds() != null &&
    // !studentDTO.getCourseIds().isEmpty()) {
    // List<Course> courses =
    // courseRepository.findAllById(studentDTO.getCourseIds());
    // student.setCourses(courses);
    // }

    // // Set the reference to the Student in the StudentIdCard entity (if present)
    // if (student.getStudentIdCard() != null) {
    // student.getStudentIdCard().setStudent(student);
    // }

    // // Set the reference to the Student in each Book entity (if present)
    // if (student.getBooks() != null) {
    // student.getBooks().forEach(book -> book.setStudent(student));
    // }

    // // Save the student entity to the database
    // Student savedStudent = studentRepository.save(student);

    // // Map the saved Student entity back into a StudentDTO and return
    // return modelMapper.map(savedStudent, StudentDTO.class);
    // }

    public StudentDTO findStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Student not found"));
        return modelMapper.map(student, StudentDTO.class);
    }

    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {

        // Find the student by ID, or throw an exception if not found
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));

        // Maps fields from StudentDTO to existingStudent.
        modelMapper.map(studentDTO, existingStudent);

        // // Encode the password if it's being updated
        // if (studentDTO.getPassword() != null && !studentDTO.getPassword().isEmpty())
        // {
        // student.setPassword(passwordEncoder.encode(studentDTO.getPassword()));
        // }

        // Handle courses
        if (studentDTO.getCourseIds() != null && !studentDTO.getCourseIds().isEmpty()) {
            List<Course> courses = courseRepository.findAllById(studentDTO.getCourseIds());
            existingStudent.setCourses(courses);
        }

        // // Update the StudentIdCard
        // if (studentDTO.getStudentIdCard() != null) {
        // existingStudent.getStudentIdCard().setStudent(student); // Set the Student
        // reference in StudentIdCard
        // }
        // Handle books
        if (studentDTO.getBooks() != null && !studentDTO.getBooks().isEmpty()) {
            List<Book> books = studentDTO.getBooks().stream()
                    .map(bookDTO -> modelMapper.map(bookDTO, Book.class))
                    .collect(Collectors.toList());
            existingStudent.setBooks(books);
        }
        // // Update the Books
        // if (studentDTO.getBooks() != null) {
        // existingStudent.getBooks().forEach(book -> book.setStudent(student)); // Set
        // the Student reference in Books
        // }

        // Update courses if courseIds are provided
        if (studentDTO.getCourseIds() != null && !studentDTO.getCourseIds().isEmpty()) {
            List<Course> courses = courseRepository.findAllById(studentDTO.getCourseIds());
            existingStudent.setCourses(courses);

        }

        // Save the updated student entity
        Student updatedStudent = studentRepository.save(existingStudent);

        // Return the updated student as a DTO
        return modelMapper.map(updatedStudent, StudentDTO.class);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}



// {
// "id": 0,
// "firstname": "shuayb",
// "lastname": "moha",
// "email": "moha@1gmail.com",
// "password": "password566",
// "age": 22,
// "books": [
// {
// "bookname": "Python",
// "studentId": 8
// },
// {
// "bookname": "Django",
// "studentId": 8
// }
// ],
// "studentIdCard": {
// "cardNumber": 89567,
// "studentId": 8
// },
// "courseIds": [
// 2,3
// ]
// }

