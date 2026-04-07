package com.example.session05.controller;

import com.example.session05.dto.request.InstructorCreateRequest;
import com.example.session05.dto.response.ApiResponse;
import com.example.session05.entity.Instructor;
import com.example.session05.repository.InstructorRepository;
import com.example.session05.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;
    private final InstructorRepository instructorRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getListInstructors() {
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Fetched instructors successfully", instructorService.findAll())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Long id) {
        try {
            Instructor instructor = instructorService.findById(id);
            return ResponseEntity.ok(
                    new ApiResponse<>(true, "Fetched instructor successfully", instructor)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> saveInstructor(@RequestBody InstructorCreateRequest req) {
        Instructor created = instructorService.save(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Created instructor successfully", created));
    }

    @GetMapping("/exist")
    public ResponseEntity<?> checkExistInstructor(@RequestParam String email) {
        boolean exists = instructorRepository.existsByEmail(email);
        return new ResponseEntity<>(exists ? HttpStatus.OK : HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<?> getInstructorByEmail(@RequestParam String email) {
        List<Instructor> instructors = instructorRepository.findByEmail(email);
        if (instructors.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(instructors, HttpStatus.OK);
        }
    }
}