package com.example.manyToMany.controller;

import com.example.manyToMany.DTO.create.CreateCourseDTO;
import com.example.manyToMany.DTO.response.CourseResponseDTO;
import com.example.manyToMany.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService courseService;

    // GET  /course
    @GetMapping()
    public List<CourseResponseDTO> findAllCourses() {
        return courseService.findAll();
    }

    // GET  /course/{id}
    @GetMapping("/{id}")
    public CourseResponseDTO findAllById(@PathVariable int id) {
        return courseService.findAllById(id);
    }

    // POST  /course
    @PostMapping()
    public CourseResponseDTO createCourse(@RequestBody CreateCourseDTO dto) {
        return courseService.createCourse(dto);
    }

    // DELETE  /course/{id}
    @DeleteMapping("/{id}")
    public CourseResponseDTO deleteById(@PathVariable int id) {
        return courseService.deleteById(id);
    }

    // PUT  /course/{id}
    @PutMapping("/{id}")
    public CourseResponseDTO updateCourse(@PathVariable int id, @RequestBody CreateCourseDTO dto) {
        return courseService.updateCourse(id, dto);
    }
}
