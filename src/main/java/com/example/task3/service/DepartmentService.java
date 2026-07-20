package com.example.task3.service;

import com.example.task3.DTO.DepartmentCourseAssign;
import com.example.task3.DTO.DepartmentCreate;
import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Course;
import com.example.task3.model.Department;
import com.example.task3.repository.CourseRepository;
import com.example.task3.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    public DepartmentService(DepartmentRepository departmentRepository,CourseRepository courseRepository) {
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }
    @Transactional
    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Department with id: " + id + " not found")
        );
    }
    @Transactional
    public  Department addDepartment(DepartmentCreate department) {
        Department newDepartment = new Department();
        newDepartment.setDepartmentName(department.getDepartmentName());
        newDepartment.setHod(department.getHod());
        return departmentRepository.save(newDepartment);
    }
    @Transactional
    public Department updateDepartment(Long id, DepartmentCreate department) {
        Department oldDepartment = departmentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Department with id: " + id + " not found")
        );
        oldDepartment.setDepartmentName(department.getDepartmentName());
        oldDepartment.setHod(department.getHod());
        return departmentRepository.save(oldDepartment);
    }

    @Transactional
    public Department addCourseToDepartement(Long departmentId, DepartmentCourseAssign dto)
    {
        Department department = getDepartmentById(departmentId);
        Set<Long> uniqueCourseId=new HashSet<>(dto.getCourseIds());
        List<Course> courses=courseRepository.findAllById(uniqueCourseId);
        if (courses.size() != uniqueCourseId.size()) {
            throw new ResourceNotFoundException(
                    "One or more course IDs were not found"
            );
        }
        for(Course course:courses)
        {
            if (!department.getCourses().contains(course)) {
                department.getCourses().add(course);
            }

            if (!course.getDepartments().contains(department)) {
                course.getDepartments().add(department);
            }
        }
        return departmentRepository.save(department);

    }
}
