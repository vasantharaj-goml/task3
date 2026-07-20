package com.example.task3.service;

import com.example.task3.DTO.StudentProfileCreate;
import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.StudentProfile;
import com.example.task3.repository.StudentProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentProfileService {
    private final StudentProfileRepository studentProfileRepository;
    public StudentProfileService(StudentProfileRepository studentProfileRespository)
    {
        this.studentProfileRepository=studentProfileRespository;
    }
    @Transactional
    public StudentProfile saveProfile(StudentProfileCreate profile)
    {
        StudentProfile newStudentProfile=new StudentProfile();
        newStudentProfile.setCgpa(profile.getCgpa());
        newStudentProfile.setAddress(profile.getAddress());
        return studentProfileRepository.save(newStudentProfile);
    }
    @Transactional
    public List<StudentProfile> getAllProfiles()
    {
        return studentProfileRepository.findAll();
    }
    @Transactional
    public StudentProfile getProfileById(Long id)
    {
        return studentProfileRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Student Profile Not Found with id: " + id));
    }
    @Transactional
    public StudentProfile updateProfile(Long id, StudentProfileCreate profile)
    {
        StudentProfile existing =getProfileById(id);
        existing.setCgpa(profile.getCgpa());
        existing.setAddress(profile.getAddress());
        return studentProfileRepository.save(existing);
    }

}
