package com.test.ankit.repository;

import com.test.ankit.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int save(Student student) {
        String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";
        return jdbc.update(sql,
                student.getName(),
                student.getEmail(),
                student.getCourse());
    }

    public List<Student> findAll() {
        String sql = "SELECT * FROM students";

        return jdbc.query(sql, (rs, rowNum) -> new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("course")
        ));
    }

    public Student findById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        return jdbc.queryForObject(sql, (rs, rowNum) -> new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("course")
        ), id);
    }

    public int update(int id, Student student) {
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        return jdbc.update(sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                id);
    }

    public int delete(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        return jdbc.update(sql, id);
    }
}