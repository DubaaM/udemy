package com.example.udemy.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import com.example.udemy.repository.CourseRepository;
import com.example.udemy.repository.EnrollmentRepository;
import com.example.udemy.repository.LessonRepository;
import com.example.udemy.dto.course.CourseCardDto;
import com.example.udemy.dto.course.CourseDetailDto;
import com.example.udemy.dto.course.CourseForm;
import com.example.udemy.dto.lesson.LessonDto;
import com.example.udemy.entity.Course;
import com.example.udemy.enums.CourseStatus;
import com.example.udemy.exception.ObjectNotFoundException;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CourseService(CourseRepository courseRepository,
                         LessonRepository lessonRepository,
                         EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional(readOnly = true)
    public List<CourseCardDto> findPublishedCourses() {
        return courseRepository.findByStatusAndDeletedAtIsNullOrderByCreatedAtDesc(CourseStatus.PUBLISHED)
                .stream()
                .map(CourseCardDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('TEACHER')")
    public List<CourseCardDto> findTeacherCourses(Long teacherId) {
        return courseRepository.findByTeacherIdAndDeletedAtIsNullOrderByCreatedAtDesc(teacherId)
                .stream()
                .map(CourseCardDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    @PreAuthorize("@coursePermission.canViewCourseDetail(#slug, authentication)")
    public CourseDetailDto findVisibleCourseDetail(String slug) {
        Course course = courseRepository.findBySlugAndDeletedAtIsNull(slug)
                .orElseThrow(() -> new ObjectNotFoundException("Kurz", slug));

        return createCourseDetailDto(course);
    }

    private CourseDetailDto createCourseDetailDto(Course course) {
        List<LessonDto> lessons = lessonRepository.findByCourseIdAndDeletedAtIsNullOrderByOrderIndexAsc(course.getId())
                .stream()
                .map(LessonDto::from)
                .toList();

        long enrolledStudents = enrollmentRepository.countByCourseId(course.getId());

        return CourseDetailDto.from(course, lessons, enrolledStudents);
    }

//  sem pridáme neskôr metódu findCourseForLearning(String slug)

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('TEACHER') and @coursePermission.checkOwner(#slug, authentication)")
    public CourseForm findCourseForm(String slug) {
        Course course = courseRepository.findBySlugAndDeletedAtIsNull(slug)
                .orElseThrow(() -> new ObjectNotFoundException("Kurz", slug));

        CourseForm form = new CourseForm();
        form.setId(course.getId());
        form.setSlug(course.getSlug());
        form.setTitle(course.getTitle());
        form.setDescription(course.getDescription());
        form.setPrice(course.getPrice());
        form.setStatus(course.getStatus());

        return form;
    }

//    @Transactional
//    @PreAuthorize(...)
//    public Course createCourse(CourseForm form, Long teacherId) {
//
//    }

    @Transactional
    @PreAuthorize("hasRole('TEACHER') and @coursePermission.checkOwner(#slug, authentication)")
    public void updateCourse(String slug, CourseForm form) {
        Course course = courseRepository.findBySlugAndDeletedAtIsNull(slug)
                .orElseThrow(() -> new ObjectNotFoundException("Kurz", slug));

        course.setTitle(form.getTitle());
        course.setDescription(form.getDescription());
        course.setPrice(form.getPrice());
        course.setStatus(form.getStatus());
    }

//    @Transactional
//    @PreAuthorize(...)
//    public boolean softDeleteCourse(String slug, String confirmationTitle) {
//
//    }

}