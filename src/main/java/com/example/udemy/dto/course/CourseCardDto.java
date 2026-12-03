package com.example.udemy.dto.course;
import com.example.udemy.entity.Course;
import com.example.udemy.enums.CourseStatus;


import java.math.BigDecimal;

public class CourseCardDto {

    private Long id;
    private String slug;
    private String title;
    private String teacherFullName;
    private BigDecimal price;
    private CourseStatus status;

    public CourseCardDto(Long id, String slug, String title, String teacherFullName, BigDecimal price, CourseStatus status) {
        this.id = id;
        this.slug = slug;
        this.title = title;
        this.teacherFullName = teacherFullName;
        this.price = price;
        this.status = status;
    }

    public static CourseCardDto from(Course course) {
        String teacherFullName = course.getTeacher().getFirstName() + " " + course.getTeacher().getLastName();
        return new CourseCardDto(course.getId(), course.getSlug(), course.getTitle(), teacherFullName, course.getPrice(), course.getStatus());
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

    public String getTeacherFullName() {
        return teacherFullName;
    }

    public void setTeacherFullName(String teacherFullName) {
        this.teacherFullName = teacherFullName;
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


    // pomocné metódy
    public String getStatusLabel() {
        return status != null ? status.getLabel() : "";
    }

    public String getStatusBadgeClass() {
        return status != null ? status.getBadgeClass() : "";
    }
}
