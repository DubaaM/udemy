package com.example.udemy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.udemy.entity.Course;
import com.example.udemy.entity.Enrollment;
import com.example.udemy.enums.CourseStatus;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    @Query("SELECT c FROM Enrollment e JOIN e.course c JOIN FETCH c.teacher " +
            "WHERE e.student.id = :studentId AND c.deletedAt IS NULL AND c.status = :status " +
            "ORDER BY e.createdAt DESC")
    List<Course> findPublishedCoursesByStudentId(@Param("studentId") Long studentId,
                                                 @Param("status") CourseStatus status);

    long countByCourseId(Long courseId);

    boolean existsByCourseIdAndStudentId(Long courseId, Long studentId);

    boolean existsByCourseSlugAndStudentId(String slug, Long userId);

    Optional<Enrollment> findByCourseIdAndStudentId(Long courseId, Long studentId);
}