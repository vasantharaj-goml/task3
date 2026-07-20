package com.example.task3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DepartmentCreate {

    @NotBlank(message = "Department name is required")
    @Size(
            min = 2,
            max = 100,
            message = "Department name must be between 2 and 100 characters"
    )
    private String departmentName;

    @NotBlank(message = "HOD name is required")
    @Size(
            min = 3,
            max = 100,
            message = "HOD name must be between 3 and 100 characters"
    )
    private String hod;

    public DepartmentCreate() {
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

    public void setHod(String hod) {
        this.hod = hod;
    }
}