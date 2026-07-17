package com.example.task3.controller;

import com.example.task3.model.StudentProfile;
import com.example.task3.service.StudentProfileService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class StudentProfileController {

    private final StudentProfileService  studentProfileService;
    public StudentProfileController(StudentProfileService studentProfileService) {
        this.studentProfileService = studentProfileService;
    }
    @PostMapping
    public String saveProfile(@Valid @RequestBody StudentProfile profile)
    {
        studentProfileService.saveProfile(profile);
        return "StudentProfile Saved Successfully";
    }
    @GetMapping
    public List<StudentProfile> getAllProfiles()
    {
        return studentProfileService.getAllProfiles();
    }
    @GetMapping("/{id}")
    public StudentProfile getProfileById(@PathVariable Long id)
    {
        return studentProfileService.getProfileById(id);
    }
    @PutMapping("/{id}")
    public StudentProfile updateProfile(@PathVariable Long id,@Valid @RequestBody StudentProfile profile)
    {
        return studentProfileService.updateProfile(id, profile);
    }
    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id)
    {
         return studentProfileService.deleteProfileById(id);
    }

}
