package com.example.task3.service;

import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Instructor;
import com.example.task3.repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }
    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Instructor with id: " + id + " not found")
        );
    }
    public Instructor updateInstructor(Instructor instructor,Long id) {
        Instructor exist=instructorRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Instructor with id: " + id + " not found")
        );
        exist.setName(instructor.getName());
        exist.setPhoneNumber(instructor.getPhoneNumber());
        return instructorRepository.save(exist);
    }
    public void deleteInstructor(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Instructor with id: " + id + " not found");
        }
        instructorRepository.deleteById(id);
    }

}
