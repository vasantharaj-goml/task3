package com.example.task3.DTO;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class DepartmentCourseAssign{

    @NotEmpty(message = "At least one course ID is required")
    private List<Long> courseIds;

    public DepartmentCourseAssign() {
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }
}