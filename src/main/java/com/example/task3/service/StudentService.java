package com.example.task3.service;

import com.example.task3.DTO.StudentCreate;
import com.example.task3.exceptions.ResourceNotFoundException;
import com.example.task3.model.Course;
import com.example.task3.model.Department;
import com.example.task3.model.Student;
import com.example.task3.model.StudentProfile;
import com.example.task3.repository.CourseRepository;
import com.example.task3.repository.DepartmentRepository;
import com.example.task3.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public Student saveStudent(StudentCreate studentdto) {

        Student student=new Student();
        student.setName(studentdto.getName());
        student.setEmail(studentdto.getEmail());
        student.setAge(studentdto.getAge());
        student.setPhoneNumber(studentdto.  getPhoneNumber());
        student.setRollNumber(studentdto.getRollNumber());


        StudentProfile profile=new StudentProfile();
        profile.setCgpa(studentdto.getProfile().getCgpa());
        profile.setAddress(studentdto.getProfile().getAddress());

        student.setProfile(profile);
        profile.setStudent(student);

        Department newDepartment=departmentRepository.findById(studentdto.getDepartmentId()).orElseThrow(
                ()->new ResourceNotFoundException("Department not found with id " + studentdto.getDepartmentId())
        );
        student.setDepartment(newDepartment);
        newDepartment.getStudents().add(student);

        Set<Long> uniqueCourseId=new HashSet<>(studentdto.getCourseIds());
        List<Course> courses=courseRepository.findAllById(uniqueCourseId);
        if (courses.size() != uniqueCourseId.size()) {
            throw new ResourceNotFoundException(
                    "One or more course IDs were not found"
            );
        }
        student.setCourses(courses);
        for (Course course : courses) {
            if (!course.getStudents().contains(student)) {
                course.getStudents().add(student);
            }
        }
        return studentRepository.save(student);
    }
    @Transactional
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Student with id: " + id + " not found")
        );
    }
    @Transactional
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    @Transactional
    public Student updateStudent(Long id, StudentCreate student) {

        Student existing = getStudentById(id);

        existing.setAge(student.getAge());
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setRollNumber(student.getRollNumber());
        existing.setPhoneNumber(student.getPhoneNumber());
        if (student.getProfile() != null) {

            StudentProfile profile = existing.getProfile();

            if (profile == null) {
                profile = new StudentProfile();
                existing.setProfile(profile);
                profile.setStudent(existing);
            }

            profile.setCgpa(student.getProfile().getCgpa());
            profile.setAddress(student.getProfile().getAddress());
        }

        if (student.getDepartmentId() != null) {
            Department newDepartment = departmentRepository.findById(student.getDepartmentId()).orElseThrow(
                    () ->new ResourceNotFoundException("Department not found with id "+ student.getDepartmentId()));
            Department oldDepartment = existing.getDepartment();
            if (oldDepartment == null || !oldDepartment.getId().equals(newDepartment.getId())) {
                if (oldDepartment != null) {
                    oldDepartment.getStudents().remove(existing);
                }
                existing.setDepartment(newDepartment);

                if (!newDepartment.getStudents().contains(existing)) {
                    newDepartment.getStudents().add(existing);
                }
            }
        }
        if (student.getCourseIds() != null) {

            Set<Long> uniqueCourseIds = new HashSet<>(student.getCourseIds());
            List<Course> newCourses = courseRepository.findAllById(uniqueCourseIds);

            if (newCourses.size() != uniqueCourseIds.size()) {
                throw new ResourceNotFoundException("One or more course IDs were not found");
            }
            List<Course> oldCourses = new ArrayList<>(existing.getCourses());

            for (Course oldCourse : oldCourses) {
                if (!newCourses.contains(oldCourse)) {
                    oldCourse.getStudents().remove(existing);
                    existing.getCourses().remove(oldCourse);
                }
            }

            for (Course newCourse : newCourses) {
                if (!existing.getCourses().contains(newCourse)) {
                    existing.getCourses().add(newCourse);
                }

                if (!newCourse.getStudents().contains(existing)) {
                    newCourse.getStudents().add(existing);
                }
            }
        }

        return studentRepository.save(existing);
    }

    @Transactional
    public String deleteStudentById(Long id) {

        Student student = getStudentById(id);
        Department department = student.getDepartment();
        if (department != null) {
            department.getStudents().remove(student);
            student.setDepartment(null);
        }
        for (Course course : new ArrayList<>(student.getCourses())) {
            course.getStudents().remove(student);
        }
        student.getCourses().clear();
        studentRepository.delete(student);
        return "Student deleted with id: " + id;
    }

}
