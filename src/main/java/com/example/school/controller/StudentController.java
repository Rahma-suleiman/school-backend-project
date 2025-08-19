package com.example.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.school.dto.StudentDTO;
import com.example.school.service.StudentService;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/school/student")
// @RequestMapping("/api/school")
// @CrossOrigin(origins = "*") // Allows all origins
// http://localhost:8087/api/school/student - use this url in thunderClient
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDTO> addStudents(@RequestBody StudentDTO studentDTO) {
        StudentDTO addStudent = studentService.createStudent(studentDTO);
        return new ResponseEntity<>(addStudent, HttpStatus.CREATED);
        // OR
        // return ResponseEntity.ok(addStudent);
    }

    // @GetMapping("student/{id}")
    @GetMapping("{id}")
    // @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        StudentDTO getById = studentService.findStudentById(id);
        return ResponseEntity.ok(getById);
    }

    // @GetMapping("student")
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        List<StudentDTO> getStudents = studentService.getAllStudents();
        return new ResponseEntity<>(getStudents, HttpStatus.OK);
    }

    // @GetMapping("/email")
    // public ResponseEntity<Optional<Student>> getStudentById(@RequestParam String
    // email) {
    // Optional<Student> stud = studentService.findStudentByEmail(email);
    // if (stud != null) {
    // return ResponseEntity.ok(stud);
    // } else {
    // return ResponseEntity.notFound().build();
    // }
    // }

    // @PutMapping("student/{id}")
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> editStudent(
            @PathVariable Long id,
            @RequestBody StudentDTO studentDTO) {

        StudentDTO updatedStudent = studentService.updateStudent(id, studentDTO);
        return ResponseEntity.ok(updatedStudent);
    }

    // @DeleteMapping("student/{id}")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // @PostMapping("/{email}")
    // public ResponseEntity<StudentDTO> loginUser(@RequestParam String email, @RequestParam String password) {
    //     StudentDTO studentDTO = studentService.loginUser(email, password);
    //     return new ResponseEntity<>(studentDTO, HttpStatus.OK);
    // }

    // @PostMapping("/{email}/{password}")
    // public ResponseEntity<StudentDTO> loginUser(@PathVariable String email, @PathVariable String password) {
    //     // Call the service to validate email and password
    //     StudentDTO studentDTO = studentService.loginUser(email, password);

    //     // Return the response with the studentDTO if the login is successful
    //     return new ResponseEntity<>(studentDTO, HttpStatus.OK);
    // }

}

// How to post Student
// {
// "id": 0,
// "firstname": "amtaf",
// "lastname": "mohd",
// "email": "amtaf@gmail.com",
// "age": 22,
// "books": [
// {
// "id": 0,
// "bookname": "The Fiery Priest",
// "studentId": 0
// }
// ],
// "studentIdCard": {
// "id": 0,
// "cardNumber": 7684930,
// "studentId": 0
// },
// "enrolments": [
// {
// "id": 2,
// "courseId": 14,
// "studentId": 0
// }, {
// "id": 5,
// "courseId": 15,
// "studentId": 0
// }
// ]
// }