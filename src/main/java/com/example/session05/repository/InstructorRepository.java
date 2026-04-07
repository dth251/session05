package com.example.session05.repository;


import com.example.session05.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor,Long> {
    @Query(value = "select case when count(i) > 0 then true else false end from Instructor i where i.email = :key")
    boolean existsByEmail(@Param("key") String key);

    @Query(value = "FROM Instructor i WHERE i.email = :key")
    List<Instructor> findByEmail(@Param("key") String key);
}
