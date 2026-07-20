package com.example.task3.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public class StudentCreate {

    @NotBlank(message = "Name field cannot be blank")
    @Size(
            min = 2,
            max = 100,
            message = "Name must be between 2 and 100 characters"
    )
    private String name;

    @NotBlank(message = "Email field cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(
            value = 18,
            message = "Age must be at least 18"
    )
    private Integer age;

    @NotBlank(message = "Phone number field cannot be blank")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits"
    )
    private String phoneNumber;

    @NotBlank(message = "Roll number field cannot be blank")
    @Size(
            min = 3,
            max = 20,
            message = "Roll number must be between 3 and 20 characters"
    )
    private String rollNumber;

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    @NotNull(message = "Department ID is required")
    private Long departmentId;

    @NotEmpty(message = "At least one course ID is required")
    private List<Long> courseIds;

    @NotNull(message = "Profile is required")
    @Valid
    private StudentProfileCreate profile;


    public StudentCreate() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

//    public Long getDepartmentId() {
//        return departmentId;
//    }
//
//    public void setDepartmentId(Long departmentId) {
//        this.departmentId = departmentId;
//    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }

    public StudentProfileCreate getProfile() {
        return profile;
    }

    public void setProfile(StudentProfileCreate profile) {
        this.profile = profile;
    }
}