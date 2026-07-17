package com.example.task3.service;

import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.StudentProfile;
import com.example.task3.repository.StudentProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentProfileService {
    private final StudentProfileRepository studentProfileRepository;
    public StudentProfileService(StudentProfileRepository studentProfileRespository)
    {
        this.studentProfileRepository=studentProfileRespository;
    }
    public StudentProfile saveProfile(StudentProfile profile)
    {
        return studentProfileRepository.save(profile);
    }
    public List<StudentProfile> getAllProfiles()
    {
        return studentProfileRepository.findAll();
    }
    public StudentProfile getProfileById(Long id)
    {
        return studentProfileRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Student Profile Not Found with id: " + id));
    }
    public StudentProfile updateProfile(Long id, StudentProfile profile)
    {
        StudentProfile existing =getProfileById(id);
        existing.setCgpa(profile.getCgpa());
        existing.setAddress(profile.getAddress());
        return studentProfileRepository.save(existing);
    }
    public String deleteProfileById(Long id){
        if (!studentProfileRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student Profile Not Found with id: " + id);
        }
        studentProfileRepository.deleteById(id);
        return "Profile with id:"+id+" has been deleted";
    }
}
