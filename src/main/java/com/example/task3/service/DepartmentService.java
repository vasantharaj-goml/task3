package com.example.task3.service;

import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Department;
import com.example.task3.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }
    public Department getDepartment(Long id) {
        return departmentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Department with id: " + id + " not found")
        );
    }
    public  Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }
    public Department updateDepartment(Long id, Department department) {
        Department oldDepartment = departmentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Department with id: " + id + " not found")
        );
        oldDepartment.setDepartmentName(department.getDepartmentName());
        oldDepartment.setHod(department.getHod());
        return departmentRepository.save(oldDepartment);
    }
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}
