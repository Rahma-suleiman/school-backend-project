package com.example.school.controller;

import com.example.school.dto.CourseDTO;
import com.example.school.service.CourseService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/school/course")
// @CrossOrigin(origins = "*") // Allows all origins

public class CourseController {
    @Autowired
    private CourseService courseService;


    @PostMapping
    public ResponseEntity<CourseDTO> addCourse(@RequestBody CourseDTO courseDTO) {
        CourseDTO courseAdded = courseService.addCourse(courseDTO);
        return new ResponseEntity<>(courseAdded,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAllCourse() {
        List<CourseDTO> courseDTO = courseService.getAllCourse();
        return ResponseEntity.ok(courseDTO);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable Long id) {
        CourseDTO courseDTO = courseService.getCourseById(id);
        return ResponseEntity.ok(courseDTO);
    }

    // @GetMapping("/{courseId}")
    // public ResponseEntity<Optional<Course>> getCourseById(@PathVariable Long courseId) {
    //     Optional<Course> courseById = courseService.getCourseById(courseId);
    //     if (courseById != null) {
    //         return ResponseEntity.ok(courseById);
    //     } else {
    //         return ResponseEntity.notFound().build();
    //     }
    // }

    // @GetMapping("/courseName")
    // public ResponseEntity<Optional<Course>> getCourseByName(@RequestParam String courseName) {
    //     Optional<Course> courseByName = courseService.findCourseByName(courseName);
    //     if (courseByName != null) {
    //         return ResponseEntity.ok(courseByName);
    //     } else {
    //         return ResponseEntity.notFound().build();
    //     }
    // }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourse(
            @PathVariable("courseId") Long id,
            @RequestBody CourseDTO courseDTO) {

        courseService.updateCourse(id, courseDTO);
        return ResponseEntity.ok("Course updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

// How to post course
// {
//     "id": 0,
//     "courseName": "science",
//     "department": "educatiom",
//     "enrolments": [
//       {
//         "id": 0,
//         "courseId": 0,
//         "studentId": 12
//       }
//     ]
//   }