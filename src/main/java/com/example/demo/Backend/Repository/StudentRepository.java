package com.example.demo.Backend.Repository;

import com.example.demo.Backend.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
