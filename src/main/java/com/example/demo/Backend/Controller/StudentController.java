package com.example.demo.Backend.Controller;

import com.example.demo.Backend.Entity.Student;
import com.example.demo.Backend.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    private  final  StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    @PostMapping
    public void save(@RequestBody Student student){
        studentService.save(student);
    }
    @GetMapping
    public List<Student> findAll(){
        return  studentService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Student> findById(@PathVariable Integer id){
        return  studentService.findById(id);
    }
    @PutMapping
    public Student update(@RequestBody Student student){
        return  studentService.update(student);
    }
    @DeleteMapping
    public void Delete(@RequestBody Student student){
        studentService.delete(student);
    }

}
