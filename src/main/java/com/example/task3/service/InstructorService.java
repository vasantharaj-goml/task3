package com.example.task3.service;

import com.example.task3.DTO.InstructorCreate;
import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Course;
import com.example.task3.model.Instructor;
import com.example.task3.repository.CourseRepository;
import com.example.task3.repository.InstructorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
    public InstructorService(InstructorRepository instructorRepository, CourseRepository courseRepository) {
        this.instructorRepository = instructorRepository;
        this.courseRepository = courseRepository;
    }
    @Transactional
    public Instructor addInstructor(InstructorCreate instructor) {
        Course newCourse=courseRepository.findById(instructor.getCourseId()).orElseThrow(
                () -> new ResourceNotFoundException("Course not found with id: " + instructor.getCourseId())
        );

        Instructor newInstructor = new Instructor();
        newInstructor.setName(instructor.getName());
        newInstructor.setPhoneNumber(instructor.getPhoneNumber());
        newInstructor.setCourse(newCourse);
        newCourse.getInstructors().add(newInstructor);
        return instructorRepository.save(newInstructor);
    }
    @Transactional
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }
    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Instructor with id: " + id + " not found")
        );
    }
    @Transactional
    public Instructor updateInstructor(InstructorCreate instructor,Long id) {
        Instructor exist=getInstructorById(id);
        Course newCourse=courseRepository.findById(instructor.getCourseId()).orElseThrow(
                ()->new ResourceNotFoundException("Course not found with id: " + instructor.getCourseId())
        );
        Course oldCourse=exist.getCourse();

        exist.setName(instructor.getName());
        exist.setPhoneNumber(instructor.getPhoneNumber());

        if(oldCourse==null||!oldCourse.getId().equals(newCourse.getId()))
        {
            if(oldCourse!=null)
            {
                oldCourse.getInstructors().remove(exist);
            }
            exist.setCourse(newCourse);
            if (!newCourse.getInstructors().contains(exist)) {
                newCourse.getInstructors().add(exist);
            }
        }
        return instructorRepository.save(exist);
    }


    @Transactional
    public String deleteInstructor(Long id) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        Course course = instructor.getCourse();
        if (course != null) {
            course.getInstructors().remove(instructor);
            instructor.setCourse(null);
        }
        instructorRepository.delete(instructor);
        return "Instructor deleted with id: " + id;
    }

}
