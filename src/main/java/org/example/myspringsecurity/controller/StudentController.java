package org.example.myspringsecurity.controller;

import org.example.myspringsecurity.Service.StudentService;
import org.example.myspringsecurity.entity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping(value = "/all")
    public List<Student> getAll(){
        return studentService.findAll();
    }

    @PostMapping(value = "/save")
    public Student save(@RequestBody Student student){
        return studentService.saveStudent(student);
    }

}
