package com.example.session05.service;

import com.example.session05.entity.Course;
import com.example.session05.entity.Student;
import com.example.session05.entity.StudentEnrollment;
import com.example.session05.repository.CourseRepository;
import com.example.session05.repository.StudentEnrollmentRepository;
import com.example.session05.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentService {
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public StudentEnrollment enrollStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return studentEnrollmentRepository.save(enrollment);
    }
}
