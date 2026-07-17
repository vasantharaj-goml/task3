package com.example.task3.service;

import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Student;
import com.example.task3.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {

        return studentRepository.save(student);
    }
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Student with id: " + id + " not found")
        );
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public  Student updateStudent(Long id, Student student) {
        Student existing=getStudentById(id);
        existing.setAge(student.getAge());
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setRollNumber(student.getRollNumber());
        existing.setPhoneNumber(student.getPhoneNumber());

        return studentRepository.save(existing);
    }
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student with id: " + id + " not found");
        }
        studentRepository.deleteById(id);
    }

}
