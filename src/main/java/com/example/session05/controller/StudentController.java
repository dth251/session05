package com.example.session05.controller;

import com.example.session05.dto.request.StudentCreateRequest;
import com.example.session05.dto.response.ApiResponse;
import com.example.session05.entity.Student;
import com.example.session05.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody StudentCreateRequest req) {
        Student created = studentService.save(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Created student successfully", created));
    }
}