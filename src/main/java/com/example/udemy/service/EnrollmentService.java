package com.example.udemy.service;
import com.example.udemy.dto.course.CourseCardDto;
import com.example.udemy.entity.Enrollment;
import com.example.udemy.enums.CourseStatus;
import com.example.udemy.repository.CourseRepository;
import com.example.udemy.repository.EnrollmentRepository;
import com.example.udemy.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository,
                             UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('STUDENT')")
    public List<CourseCardDto> findStudentCourses(Long studentId) {
        return enrollmentRepository.findPublishedCoursesByStudentId(studentId, CourseStatus.PUBLISHED)
                .stream()
                .map(CourseCardDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public boolean isStudentEnrolled(Long courseId, Long studentId) {
        if (courseId == null || studentId == null) {
            return false;
        }

        return enrollmentRepository.existsByCourseIdAndStudentId(courseId, studentId);
    }

    @Transactional(readOnly = true)
    public Optional<LocalDateTime> findEnrollmentCreatedAt(Long courseId, Long studentId) {
        if (courseId == null || studentId == null) {
            return Optional.empty();
        }

        return enrollmentRepository.findByCourseIdAndStudentId(courseId, studentId)
                .map(Enrollment::getCreatedAt);
    }

//    @Transactional
//    @PreAuthorize(...)
//    public void enrollStudentToCourse(String courseSlug, Long studentId) {
//
//    }

}
