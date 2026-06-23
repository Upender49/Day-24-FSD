package com.example.demo.Backend.service;

import com.example.demo.Backend.Entity.Student;
import com.example.demo.Backend.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class StudentService {
    StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void save(Student student) {
        this.studentRepository.save(student);
    }

    public Optional<Student> findById(Integer id) {
        return this.studentRepository.findById(id);
    }

    public List<Student> findAll() {
        return this.studentRepository.findAll();
    }

    public void delete(Student student) {
        this.studentRepository.delete(student);
    }

    public Student update(Student student) {
        Optional<Student> existin = studentRepository.findById(student.getId());
        if (existin.isPresent()) {
            Student existing = existin.get();
            existing.setName(student.getName());
            existing.setAge(student.getAge());
            existing.setCourse(student.getCourse());
            existing.setEmail(student.getEmail());
            this.studentRepository.save(existing);
            return existing;
        } else {
            System.out.println("There is no record found");
        }
        throw new RuntimeException("here is no record found");
    }
}
