package com.example.udemy.repository;
import com.example.udemy.entity.Course;
import com.example.udemy.enums.CourseStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @EntityGraph(attributePaths = "teacher")
    List<Course> findByStatusAndDeletedAtIsNullOrderByCreatedAtDesc(CourseStatus status);

    @EntityGraph(attributePaths = "teacher")
    List<Course> findByTeacherIdAndDeletedAtIsNullOrderByCreatedAtDesc(Long teacherId);

    @EntityGraph(attributePaths = "teacher")
    Optional<Course> findBySlugAndDeletedAtIsNull(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndTeacherIdAndDeletedAtIsNull(String slug, Long teacherId);

    boolean existsBySlugAndStatusAndDeletedAtIsNull(String slug, CourseStatus status);
}