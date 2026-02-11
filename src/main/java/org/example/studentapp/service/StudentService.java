package org.example.studentapp.service;

import org.example.studentapp.model.Student;

import java.util.List;

public interface StudentService {
    Student save(Student student);
    List<Student> findAll();
    Student findById(Integer id);

    // mở rộng
    List<Student> findByName(String name);
}
