package com.example.school.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.CourseDTO;
import com.example.school.entity.Course;
import com.example.school.repository.CourseRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    public CourseDTO addCourse(CourseDTO courseDTO) {
        // Automatically map fields from CourseDTO to Course entity using ModelMapper to
        // be added to the DB
        Course course = modelMapper.map(courseDTO, Course.class);

        // Save the course entity
        Course savedCourse = courseRepository.save(course);

        // Map the saved Course entity back to CourseDTO and return it
        return modelMapper.map(savedCourse, CourseDTO.class);
    }

    public List<CourseDTO> getAllCourse() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Course not found"));
        return modelMapper.map(course, CourseDTO.class);
    }

    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        // Find the existing course by ID, or throw an exception if not found
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        // // Ensure the course ID in the DTO matches the one in the path parameter
        // if (courseDTO.getId() != null && !courseDTO.getId().equals(id)) {
        //     throw new IllegalArgumentException("Mismatched Course ID in path and payload");
        // }

        // // Set the ID from the path to the DTO (in case the ID is null)
        // courseDTO.setId(id);

        // Map the DTO to the existing entity (Course entity)
        modelMapper.map(courseDTO, existingCourse);

        // Save the updated course
        Course updatedCourse = courseRepository.save(existingCourse);

        // Return the updated course as a DTO
        return modelMapper.map(updatedCourse, CourseDTO.class);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

}
