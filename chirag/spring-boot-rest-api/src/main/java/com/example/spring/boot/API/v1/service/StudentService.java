package com.example.spring.boot.API.v1.service;

import com.example.spring.boot.API.v1.entity.Student;
import com.example.spring.boot.API.v1.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String createStudent(Student student) {
        studentRepository.save(student);
        return "Student created successfully";
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    public String updateStudent(Student student, Integer id) {
        studentRepository.update(student, id);
        return "Student updated successfully";
    }

    public String deleteStudent(Integer id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }
}