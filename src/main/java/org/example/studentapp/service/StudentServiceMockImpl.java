package org.example.studentapp.service;

import org.example.studentapp.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("mockStudentService")
public class StudentServiceMockImpl implements StudentService {

    private final List<Student> data = new ArrayList<>();

    @Override
    public Student save(Student student) {
        student.setId(999);
        data.add(student);
        return student;
    }

    @Override
    public List<Student> findAll() {
        return data;
    }

    @Override
    public Student findById(Integer id) {
        return data.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Student> findByName(String name) {
        return data.stream()
                .filter(s -> s.getName() != null && s.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}
