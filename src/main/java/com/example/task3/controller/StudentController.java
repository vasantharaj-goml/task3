package com.example.task3.controller;


import com.example.task3.DTO.StudentCreate;
import com.example.task3.model.Student;
import com.example.task3.service.StudentProfileService;
import com.example.task3.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    public Student saveStudent(@Valid @RequestBody StudentCreate student) {
        return studentService.saveStudent(student);
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @PutMapping("/{id}")
    public Student updateStudent(@Valid @RequestBody StudentCreate student, @PathVariable Long id) {
        return studentService.updateStudent(id, student);
    }
    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable Long id){

        return studentService.deleteStudentById(id);
    }


}
