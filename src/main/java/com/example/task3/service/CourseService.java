package com.example.task3.service;

import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Course;
import com.example.task3.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }
    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("course  not found with id: " + id)
        );
    }
    public List<Course> getCourses(){
        return courseRepository.findAll();
    }
    public  Course updateCourse(Course course,Long id) {
        Course course1 = courseRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("course not found with id: "+id)
        );
        course1.setName(course.getName());
        course1.setCredits(course.getCredits());
        course1.setSemester(course.getSemester());
        return courseRepository.save(course1);
    }
    public void  deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
