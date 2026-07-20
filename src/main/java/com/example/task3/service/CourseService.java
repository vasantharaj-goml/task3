package com.example.task3.service;

import com.example.task3.DTO.CourseCreate;
import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Course;
import com.example.task3.model.Department;
import com.example.task3.model.Instructor;
import com.example.task3.model.Student;
import com.example.task3.repository.CourseRepository;
import com.example.task3.repository.InstructorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    public CourseService(CourseRepository courseRepository,InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }
    @Transactional
    public Course saveCourse(CourseCreate course) {
        Course newCourse=new Course();
        newCourse.setName(course.getName());
        newCourse.setCredits(course.getCredits());
        newCourse.setSemester(course.getSemester());
        return courseRepository.save(newCourse);
    }
    @Transactional
    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("course  not found with id: " + id)
        );
    }
    @Transactional
    public List<Course> getCourses(){
        return courseRepository.findAll();
    }

    @Transactional
    public  Course updateCourse(CourseCreate course, Long id) {
        Course course1 = courseRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("course not found with id: "+id)
        );
        course1.setName(course.getName());
        course1.setCredits(course.getCredits());
        course1.setSemester(course.getSemester());
        return courseRepository.save(course1);
    }
    @Transactional
    public String deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id " + id + " not found"));

        for (Student student : new ArrayList<>(course.getStudents())) {
            student.getCourses().remove(course);
        }
        course.getStudents().clear();

        for (Department department : new ArrayList<>(course.getDepartments())) {
            department.getCourses().remove(course);
        }
        course.getDepartments().clear();

        for (Instructor instructor : new ArrayList<>(course.getInstructors())) {
            instructor.setCourse(null);
        }
        course.getInstructors().clear();
        courseRepository.delete(course);
        return "Course deleted with id: " + id;
    }
}
