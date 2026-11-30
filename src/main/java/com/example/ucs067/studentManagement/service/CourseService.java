package com.example.ucs067.studentManagement.service;

import com.example.ucs067.studentManagement.entity.Course;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();
    Course addCourseToStudent(int studentId, Course course);
}