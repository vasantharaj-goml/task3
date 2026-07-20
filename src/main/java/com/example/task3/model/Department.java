package com.example.task3.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="department")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Department name is required")
    @Size(min = 2, max = 100, message = "Department name must be between 2 and 100 characters")
    private String departmentName;

    @NotBlank(message = "HOD name is required")
    @Size(min = 3, max = 100, message = "HOD name must be between 3 and 100 characters")
    private String hod;

    @JsonManagedReference("department-students")
    @OneToMany(mappedBy = "department")
    private List<Student> students=new ArrayList<>();


    @JsonManagedReference("department-courses")
    @ManyToMany
    @JoinTable(
            name = "department_course",
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses=new ArrayList<>();

    public Department() {}

    public Department(String departmentName, String hod) {
        this.departmentName = departmentName;
        this.hod = hod;
    }
    public Long getId() {
        return id;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    public String getHod() {
        return hod;
    }
    public void setHod(String hod) {this.hod = hod;}

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
