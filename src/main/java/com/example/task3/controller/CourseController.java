package com.example.task3.controller;

import com.example.task3.DTO.CourseCreate;
import com.example.task3.model.Course;
import com.example.task3.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseService;
    public  CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @PostMapping
    public Course addCourse(@Valid @RequestBody CourseCreate course) {
        return courseService.saveCourse(course);
    }
    @GetMapping
    public List<Course> getAllCourses(){
        return courseService.getCourses();
    }
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourse(id);
    }
    @PutMapping("/{id}")
    public Course updateCourse(@Valid @RequestBody CourseCreate course, @PathVariable Long id) {
        return courseService.updateCourse(course, id);
    }
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        return courseService.deleteCourse(id);
    }
}
