package com.example.session05.service;

import com.example.session05.dto.request.StudentCreateRequest;
import com.example.session05.entity.Student;
import com.example.session05.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public Student save(StudentCreateRequest req){
        Student student = new Student();
        student.setName(req.getName());
        return studentRepository.save(student);
    }
}