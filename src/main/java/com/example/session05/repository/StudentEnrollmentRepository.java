package com.example.session05.repository;

import com.example.session05.entity.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment,Long> {
}
