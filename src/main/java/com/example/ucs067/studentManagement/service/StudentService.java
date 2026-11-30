package com.example.ucs067.studentManagement.service;

import com.example.ucs067.studentManagement.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(int id);
    Student createStudent(Student student);
    Student updateStudent(int id, Student updated);
    void deleteStudent(int id);
    Page<Student> getStudentsPage(Pageable pageable);
    List<Student> getStudentsSortedByName();
    List<Student> searchByName(String name);
    List<Student> searchByNameContaining(String keyword);
    List<Student> searchByEmail(String email);
}