package com.example.ucs067.studentManagement.service.impl;

import com.example.ucs067.studentManagement.entity.Student;
import com.example.ucs067.studentManagement.exception.ResourceNotFoundException;
import com.example.ucs067.studentManagement.repository.StudentRepository;
import com.example.ucs067.studentManagement.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    @Transactional
    public Student createStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public Student updateStudent(int id, Student updated) {
        Student existing = getStudentById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return studentRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteStudent(int id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Student> getStudentsPage(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getStudentsSortedByName() {
        return studentRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> searchByName(String name) {
        return studentRepository.findByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> searchByNameContaining(String keyword) {
        return studentRepository.findByNameContaining(keyword);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> searchByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
}