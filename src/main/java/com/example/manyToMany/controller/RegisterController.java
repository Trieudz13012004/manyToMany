package com.example.manyToMany.controller;

import com.example.manyToMany.DTO.create.CreateRegisterDTO;
import com.example.manyToMany.DTO.response.RegisterResponseDTO;
import com.example.manyToMany.service.CourseService;
import com.example.manyToMany.service.RegisterService;
import com.example.manyToMany.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    private CourseService courseService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }
    // GET /register
    @GetMapping
    public List<RegisterResponseDTO> findAllRegisters() {
        return registerService.findAllRegisters();
    }

    // GET /register/{id}
    @GetMapping("/{id}")
    public RegisterResponseDTO getRegisterById(@PathVariable int id) {
        return registerService.getRegisterById(id);
    }

    // POST /register
    @PostMapping
    public RegisterResponseDTO createRegister(
            @RequestBody CreateRegisterDTO dto) {
        return registerService.createRegister(dto);
    }

    // DELETE /register/{id}
    @DeleteMapping("/{id}")
    public RegisterResponseDTO deleteById(@PathVariable int id) {
        return registerService.deleteById(id);
    }

    // PUT /register/{id}
    @PutMapping("/{id}")
    public RegisterResponseDTO updateRegister(@PathVariable int id, @RequestBody CreateRegisterDTO dto) {
        return registerService.updateRegister(id, dto);
    }
}
