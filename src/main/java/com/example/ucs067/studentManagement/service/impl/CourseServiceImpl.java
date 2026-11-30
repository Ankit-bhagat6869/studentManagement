package com.example.ucs067.studentManagement.service.impl;

import com.example.ucs067.studentManagement.entity.Course;
import com.example.ucs067.studentManagement.entity.Student;
import com.example.ucs067.studentManagement.exception.ResourceNotFoundException;
import com.example.ucs067.studentManagement.repository.CourseRepository;
import com.example.ucs067.studentManagement.repository.StudentRepository;
import com.example.ucs067.studentManagement.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    @Transactional
    public Course addCourseToStudent(int studentId, Course course) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));
        course.setStudent(student);
        return courseRepository.save(course);
    }
}