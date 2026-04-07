package com.example.session05.controller;

import com.example.session05.dto.request.CourseCreateRequest;
import com.example.session05.dto.request.CourseUpdateRequest;
import com.example.session05.dto.response.ApiResponse;
import com.example.session05.dto.response.CourseResponse;
import com.example.session05.dto.response.CourseResponseV2;
import com.example.session05.dto.response.PageResponse;
import com.example.session05.entity.Course; // Chỉ dùng tạm nếu Service chưa map sang DTO
import com.example.session05.entity.CourseStatus;
import com.example.session05.service.CourseService;
import jakarta.validation.Valid; // Bổ sung import này
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponseV2>>> getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            @RequestParam(defaultValue = "ACTIVE") CourseStatus status) {
        PageResponse<CourseResponseV2> coursePage = courseService.getPagedCoursesByStatusV2(page, size, sortBy, direction, status);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Fetched courses successfully", coursePage)
        );
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getPagedCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {
        PageResponse<CourseResponse> coursePage = courseService.getPagedCourses(page, size, sortBy, direction);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Fetched paged courses successfully", coursePage)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        try {
            // Lời khuyên: Ở Service nên có hàm trả về CourseResponse thay vì Course Entity
            Course course = courseService.findById(id);
            return ResponseEntity.ok(
                    new ApiResponse<>(true, "Fetched course successfully", course)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    // Thêm @Valid vào trước @RequestBody
    public ResponseEntity<ApiResponse<Course>> addCourse(@Valid @RequestBody CourseCreateRequest req) {
        Course created = courseService.createCourse(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Created course successfully", created));
    }

    @PutMapping("/{id}")
    // Thêm @Valid vào trước @RequestBody
    public ResponseEntity<ApiResponse<Course>> updateCourse(@Valid @RequestBody CourseUpdateRequest req, @PathVariable Long id) {
        try {
            Course updatedCourse = courseService.updateCourse(id, req);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ApiResponse<>(true, "Course updated", updatedCourse)
                    );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }
}