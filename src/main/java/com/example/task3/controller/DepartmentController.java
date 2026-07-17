package com.example.task3.controller;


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
    public Department addDepartment(@Valid @RequestBody Department department) {
        return departmentService.addDepartment(department);
    }
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getDepartments();
    }
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartment(id);
    }
    @PutMapping("/{id}")
    public Department updateDepartment(@Valid @RequestBody Department department,@PathVariable Long id) {
        return departmentService.updateDepartment(id, department);
    }
    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }
}
