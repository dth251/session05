package com.example.session05.repository;

import com.example.session05.dto.response.CourseResponseV2;
import com.example.session05.entity.Course;
import com.example.session05.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("SELECT c FROM Course c WHERE c.courseStatus = :status")
    Page<Course> findAllByStatus(@Param("status") CourseStatus status, Pageable pageable);

    // Đã thêm ".session05" vào giữa com.example và .dto
    @Query("SELECT new com.example.session05.dto.response.CourseResponseV2(c.id, c.title, c.courseStatus) FROM Course c WHERE c.courseStatus = :status")
    Page<CourseResponseV2> findAllByStatusV2(@Param("status") CourseStatus status, Pageable pageable);
}