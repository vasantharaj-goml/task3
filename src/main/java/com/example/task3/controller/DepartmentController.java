package com.example.task3.controller;


import com.example.task3.DTO.CourseCreate;
import com.example.task3.DTO.DepartmentCourseAssign;
import com.example.task3.DTO.DepartmentCreate;
import com.example.task3.model.Department;
import com.example.task3.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }
    @PostMapping
    public Department addDepartment(@Valid @RequestBody DepartmentCreate department) {
        return departmentService.addDepartment(department);
    }
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getDepartments();
    }
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }
    @PutMapping("/{id}")
    public Department updateDepartment(@Valid @RequestBody DepartmentCreate department,@PathVariable Long id) {
        return departmentService.updateDepartment(id, department);
    }
    @PutMapping("/{id}/courses")
    public Department addCourse(@PathVariable Long id, @Valid @RequestBody DepartmentCourseAssign dto) {
        return departmentService.addCourseToDepartement(id, dto);
    }
}
