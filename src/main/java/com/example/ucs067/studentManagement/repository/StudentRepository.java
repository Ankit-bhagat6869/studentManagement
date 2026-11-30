package com.example.ucs067.studentManagement.repository;

import com.example.ucs067.studentManagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByName(String name);
    List<Student> findByNameContaining(String keyword);
    List<Student> findByEmail(String email);
}