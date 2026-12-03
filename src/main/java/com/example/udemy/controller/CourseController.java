package com.example.udemy.controller;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.udemy.config.UserPrincipal;
import com.example.udemy.dto.course.CourseDetailDto;
import com.example.udemy.dto.course.CourseForm;
import com.example.udemy.dto.lesson.LessonDto;
import com.example.udemy.service.CourseService;
import com.example.udemy.service.EnrollmentService;

import java.util.List;

import java.util.List;

@Controller
public class CourseController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public CourseController(CourseService courseService, EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("courses", courseService.findPublishedCourses());
        return "course/index";
    }

    @GetMapping("/course/{courseSlug}")
    public String viewCourseDetail(@PathVariable String courseSlug,
                                   @AuthenticationPrincipal UserPrincipal principal,
                                   Model model) {
        Long userId = principal != null ? principal.getId() : null;
        CourseDetailDto course = courseService.findVisibleCourseDetail(courseSlug);
        boolean isOwner = course.getTeacherId().equals(userId);

        boolean isEnrolled = enrollmentService.isStudentEnrolled(course.getId(), userId);
        List<LessonDto> lessons = course.getLessons();

        model.addAttribute("course", course);
        model.addAttribute("lessons", lessons);
        model.addAttribute("isOwner", isOwner);
        model.addAttribute("isEnrolled", isEnrolled);
        model.addAttribute("enrollmentCreatedAt", enrollmentService.findEnrollmentCreatedAt(course.getId(), userId).orElse(null));
        return "course/detail";
    }

//    @PostMapping("/course/{courseSlug}/enroll")
//    public String enrollStudentToCourse(...) {
//
//    }

    @GetMapping("/student/my-courses")
    public String viewStudentCourses(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("courses", enrollmentService.findStudentCourses(principal.getId()));
        return "course/my-courses";
    }

    @GetMapping("/teacher/my-learning")
    public String viewTeacherCourses(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("courses", courseService.findTeacherCourses(principal.getId()));
        return "course/my-learning";
    }

//    @GetMapping("/teacher/add-course")
//    public String showAddCourseForm(Model model) {
//
//    }

//    @PostMapping("/teacher/save-course")
//    public String saveCourse(...) {
//
//    }

    @GetMapping("/teacher/course/{courseSlug}/edit")
    public String showEditCourseForm(@PathVariable String courseSlug,
                                     Model model) {
        model.addAttribute("courseForm", courseService.findCourseForm(courseSlug));
        return "course/form";
    }

    @PostMapping("/teacher/course/{courseSlug}")
    public String updateCourse(@PathVariable String courseSlug,
                               @Valid @ModelAttribute("courseForm") CourseForm courseForm,
                               BindingResult bindingResult) {
        courseForm.setSlug(courseSlug);

        if (bindingResult.hasErrors()) {
            return "course/form";
        }

        courseService.updateCourse(courseSlug, courseForm);
        return "redirect:/course/" + courseSlug;
    }

//    @PostMapping("/teacher/course/{courseSlug}/delete")
//    public String deleteCourse(...) {
//
//    }
}