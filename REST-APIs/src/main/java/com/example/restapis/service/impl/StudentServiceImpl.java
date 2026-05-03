package com.example.restapis.service.impl;

import com.example.restapis.dto.StudentDto;
import com.example.restapis.entity.Student;
import com.example.restapis.repository.StudentRepository;
import com.example.restapis.service.StudentService;
import jakarta.persistence.Entity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student>students=studentRepository.findAll();
        return students.stream().map(
                student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {return studentRepository.findById(id).orElseThrow(() ->new IllegalArgumentException("Student not found with id "+id));
    }

}
