package com.example.restapis.controller;

import com.example.restapis.dto.StudentDto;
import com.example.restapis.entity.Student;
import com.example.restapis.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/student")
    public List<StudentDto> getStudent(){
        return studentService.getAllStudents();
    }

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);

    }
}
