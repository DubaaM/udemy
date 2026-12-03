package com.example.udemy.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.udemy.entity.Lesson;

import java.util.List;
import java.util.Optional;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByCourseIdOrderByOrderIndexAsc(Long courseId);

    List<Lesson> findByCourseIdAndDeletedAtIsNullOrderByOrderIndexAsc(Long courseId);

    Optional<Lesson> findByIdAndCourseId(Long id, Long courseId);

    Optional<Lesson> findByIdAndCourseIdAndDeletedAtIsNull(Long id, Long courseId);

}
