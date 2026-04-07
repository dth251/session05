package com.example.session05.service;


import com.example.session05.dto.request.CourseCreateRequest;
import com.example.session05.dto.request.CourseUpdateRequest;
import com.example.session05.dto.response.CourseResponse;
import com.example.session05.dto.response.CourseResponseV2;
import com.example.session05.dto.response.PageResponse;
import com.example.session05.entity.Course;
import com.example.session05.entity.CourseStatus;
import com.example.session05.entity.Instructor;
import com.example.session05.repository.CourseRepository;
import com.example.session05.repository.InstructorRepository;
import com.example.session05.repository.StudentEnrollmentRepository;
import com.example.session05.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final StudentRepository studentRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Course findById(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public Course createCourse(CourseCreateRequest req) {
        Course course = new Course();
        course.setTitle(req.getTitle());
        course.setCourseStatus(req.getStatus());
        Instructor instructor = instructorRepository.findById(req.getInstructorId()).orElseThrow(() -> new RuntimeException("Instructor not found with id: " + req.getInstructorId()));
        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseUpdateRequest req) {
        Course course = findById(id);
        course.setTitle(req.getTitle());
        course.setCourseStatus(req.getStatus());
        Instructor instructor = instructorRepository.findById(req.getInstructorId()).orElseThrow(() -> new RuntimeException("Instructor not found with id: " + req.getInstructorId()));
        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        // Safety check for page parameter
        if (page < 0) {
            page = 0;
        }

        // Set default sort field if not provided
        String sortField = (sortBy == null || sortBy.isEmpty()) ? "id" : sortBy;

        // Create Sort object
        Sort sort = Sort.by(direction, sortField);

        // Create Pageable object
        PageRequest pageRequest = PageRequest.of(page, size, sort);

        // Fetch data from database
        Page<Course> coursePage = courseRepository.findAll(pageRequest);

        // Map Page<Course> to PageResponse<CourseResponse>
        List<CourseResponse> courseResponses = coursePage.getContent().stream()
                .map(this::mapCourseToResponse)
                .toList();

        return PageResponse.<CourseResponse>builder()
                .items(courseResponses)
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems((int) coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }

    public PageResponse<CourseResponse> getPagedCoursesByStatus(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        // Safety check for page parameter
        if (page < 0) {
            page = 0;
        }

        // Set default sort field if not provided
        String sortField = (sortBy == null || sortBy.isEmpty()) ? "id" : sortBy;

        // Create Sort object
        Sort sort = Sort.by(direction, sortField);

        // Create Pageable object
        PageRequest pageRequest = PageRequest.of(page, size, sort);

        // Fetch data from database
        Page<Course> coursePage = courseRepository.findAllByStatus(status, pageRequest);

        // Map Page<Course> to PageResponse<CourseResponse>
        List<CourseResponse> courseResponses = coursePage.getContent().stream()
                .map(this::mapCourseToResponse)
                .toList();

        return PageResponse.<CourseResponse>builder()
                .items(courseResponses)
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems((int) coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }

    public PageResponse<CourseResponseV2> getPagedCoursesByStatusV2(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        // Safety check for page parameter
        if (page < 0) {
            page = 0;
        }

        // Set default sort field if not provided
        String sortField = (sortBy == null || sortBy.isEmpty()) ? "id" : sortBy;

        // Create Sort object
        Sort sort = Sort.by(direction, sortField);

        // Create Pageable object
        PageRequest pageRequest = PageRequest.of(page, size, sort);

        // Fetch data from database
        Page<CourseResponseV2> coursePage = courseRepository.findAllByStatusV2(status, pageRequest);

        return PageResponse.<CourseResponseV2>builder()
                .items(coursePage.getContent())
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems((int) coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }

    private CourseResponse mapCourseToResponse(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .courseStatus(course.getCourseStatus() != null ? course.getCourseStatus().toString() : null)
                .instructorId(course.getInstructor() != null ? course.getInstructor().getId() : null)
                .instructorName(course.getInstructor() != null ? course.getInstructor().getName() : null)
                .build();
    }
}
