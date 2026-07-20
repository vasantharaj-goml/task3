package com.example.task3.controller;


import com.example.task3.DTO.InstructorCreate;
import com.example.task3.model.Instructor;
import com.example.task3.service.InstructorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructor")
public class InstructorController {
    private final InstructorService instructorService;
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }
    @PostMapping
    public Instructor createInstructor(@Valid @RequestBody InstructorCreate instructor) {
        return instructorService.addInstructor(instructor);
    }
    @GetMapping
    public List<Instructor> getAllInstructors() {
        return instructorService.getAllInstructors();
    }
    @GetMapping("/{id}")
    public Instructor getInstructorById(@PathVariable Long id) {
        return instructorService.getInstructorById(id);
    }
    @PutMapping("/{id}")
    public Instructor updateInstructor(@PathVariable Long id, @Valid @RequestBody InstructorCreate instructor) {
        return instructorService.updateInstructor(instructor, id);
    }
    @DeleteMapping("/{id}")
    public String deleteInstructor(@PathVariable Long id) {
        return instructorService.deleteInstructor(id);
    }


}
