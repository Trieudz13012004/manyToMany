package com.example.manyToMany.controller;

import com.example.manyToMany.DTO.create.CreateStudentDTO;
import com.example.manyToMany.DTO.response.StudentResponseDTO;
import com.example.manyToMany.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping()
    public List<StudentResponseDTO> findAllStudents(){
        return studentService.findAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDTO findById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    @PostMapping()
    public StudentResponseDTO createStudent(@RequestBody CreateStudentDTO dto) {
        return studentService.createStudent(dto);
    }

    @DeleteMapping("/{id}")
    public StudentResponseDTO deleteById(@PathVariable int id) {
        return studentService.deleteById(id);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable int id, @RequestBody CreateStudentDTO dto) {
        return studentService.updateStudent(id, dto);
    }
}
