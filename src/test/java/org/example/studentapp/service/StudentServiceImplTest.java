package org.example.studentapp.service;

import org.example.studentapp.model.Student;
import org.example.studentapp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    StudentRepository repository;

    @InjectMocks
    StudentServiceImpl service;

    @Test
    void findAll_shouldReturnList() {
        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Long");

        when(repository.findAll()).thenReturn(List.of(s1));

        List<Student> result = service.findAll();

        assertEquals(1, result.size());
        assertEquals("Long", result.get(0).getName());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findByName_shouldCallRepository() {
        when(repository.findByNameContainingIgnoreCase("long")).thenReturn(List.of());

        service.findByName("long");

        verify(repository, times(1)).findByNameContainingIgnoreCase("long");
    }
}
