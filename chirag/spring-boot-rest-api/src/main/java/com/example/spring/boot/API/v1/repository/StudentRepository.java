package com.example.spring.boot.API.v1.repository;

import com.example.spring.boot.API.v1.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Student student) {
        return jdbcTemplate.update("INSERT INTO student (name, email, course) VALUES(?,?,?)",
                student.getName(), student.getEmail(), student.getCourse());
    }

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM student", new BeanPropertyRowMapper<>(Student.class));
    }

    public Student findById(Integer id) {
        return jdbcTemplate.queryForObject("SELECT * FROM student WHERE id=?", 
                new BeanPropertyRowMapper<>(Student.class), id);
    }

    public int update(Student student, Integer id) {
        return jdbcTemplate.update("UPDATE student SET name=?, email=?, course=? WHERE id=?",
                student.getName(), student.getEmail(), student.getCourse(), id);
    }

    public int deleteById(Integer id) {
        return jdbcTemplate.update("DELETE FROM student WHERE id=?", id);
    }
}