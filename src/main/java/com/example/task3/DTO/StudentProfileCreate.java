package com.example.task3.DTO;

import jakarta.validation.constraints.*;

public class StudentProfileCreate {

    @NotNull(message = "CGPA cannot be null")
    @DecimalMin(
            value = "0.00",
            message = "CGPA must be at least 0.00"
    )
    @DecimalMax(
            value = "10.00",
            message = "CGPA must not exceed 10.00"
    )
    private Double cgpa;

    @NotBlank(message = "Address cannot be blank")
    @Size(
            min = 5,
            max = 255,
            message = "Address must be between 5 and 255 characters"
    )
    private String address;

    public StudentProfileCreate() {
    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}