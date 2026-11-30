package com.example.ucs067.studentManagement.controller;

import com.example.ucs067.studentManagement.entity.Student;
import com.example.ucs067.studentManagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        Student created = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @Valid @RequestBody Student student) {
        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Student>> getStudentsPage(Pageable pageable) {
        return ResponseEntity.ok(studentService.getStudentsPage(pageable));
    }

    @GetMapping("/sort/name")
    public ResponseEntity<List<Student>> getStudentsSortedByName() {
        return ResponseEntity.ok(studentService.getStudentsSortedByName());
    }

    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Student>> searchByName(@PathVariable String name) {
        return ResponseEntity.ok(studentService.searchByName(name));
    }

    @GetMapping("/search/name/contains/{keyword}")
    public ResponseEntity<List<Student>> searchByNameContaining(@PathVariable String keyword) {
        return ResponseEntity.ok(studentService.searchByNameContaining(keyword));
    }

    @GetMapping("/search/email/{email}")
    public ResponseEntity<List<Student>> searchByEmail(@PathVariable String email) {
        return ResponseEntity.ok(studentService.searchByEmail(email));
    }
}