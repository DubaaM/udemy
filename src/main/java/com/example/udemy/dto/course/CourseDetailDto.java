package com.example.udemy.dto.course;

import com.example.udemy.dto.lesson.LessonDto;
import com.example.udemy.entity.Course;
import com.example.udemy.enums.CourseStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CourseDetailDto {

    private Long id;
    private String slug;
    private String title;
    private String description;
    private BigDecimal price;
    private CourseStatus status;
    private Long teacherId;
    private String teacherFullName;
    private LocalDateTime updatedAt;
    private long enrolledStudents;
    private List<LessonDto> lessons;

    public CourseDetailDto(Long id,
                           String slug,
                           String title,
                           String description,
                           BigDecimal price,
                           CourseStatus status,
                           Long teacherId,
                           String teacherFullName,
                           LocalDateTime updatedAt,
                           long enrolledStudents,
                           List<LessonDto> lessons) {
        this.id = id;
        this.slug = slug;
        this.title = title;
        this.description = description;
        this.price = price;
        this.status = status;
        this.teacherId = teacherId;
        this.teacherFullName = teacherFullName;
        this.updatedAt = updatedAt;
        this.enrolledStudents = enrolledStudents;
        this.lessons = lessons;
    }

    public static CourseDetailDto from(Course course, List<LessonDto> lessons, long enrolledStudents) {
        String teacherFullName = course.getTeacher().getFirstName() + " " + course.getTeacher().getLastName();
        return new CourseDetailDto(
                course.getId(),
                course.getSlug(),
                course.getTitle(),
                course.getDescription(),
                course.getPrice(),
                course.getStatus(),
                course.getTeacher().getId(),
                teacherFullName,
                course.getUpdatedAt(),
                enrolledStudents,
                lessons
        );
    }
    // get a set metódy
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherFullName() {
        return teacherFullName;
    }

    public void setTeacherFullName(String teacherFullName) {
        this.teacherFullName = teacherFullName;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(long enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public List<LessonDto> getLessons() {
        return lessons;
    }

    public void setLessons(List<LessonDto> lessons) {
        this.lessons = lessons;
    }

    // pomocné metódy
    public String getStatusLabel() {
        return status != null ? status.getLabel() : "";
    }

    public String getStatusBadgeClass() {
        return status != null ? status.getBadgeClass() : "";
    }
}
