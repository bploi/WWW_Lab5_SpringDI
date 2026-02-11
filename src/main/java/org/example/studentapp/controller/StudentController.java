package org.example.studentapp.controller;

import org.example.studentapp.model.Student;
import org.example.studentapp.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    // Mặc định sẽ dùng @Primary = jpaStudentService
    public StudentController(StudentService service) {
        this.service = service;
    }

    // Nếu muốn ép dùng mock thì đổi constructor thành cái này:
    // public StudentController(@Qualifier("mockStudentService") StudentService service) {
    //     this.service = service;
    // }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping
    public List<Student> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Integer id) {
        return service.findById(id);
    }

    // Mở rộng: tìm theo name
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        return service.findByName(name);
    }
}
