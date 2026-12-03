package com.example.udemy.config;


import com.example.udemy.enums.CourseStatus;
import com.example.udemy.repository.CourseRepository;
import com.example.udemy.repository.EnrollmentRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class CoursePermission {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CoursePermission(CourseRepository courseRepository,
                            EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    // AUTORIZAČNÉ PRAVIDLÁ

    public boolean checkOwner(String slug, Authentication authentication) {
        validateSlug(slug);

        Long userId = getUserId(authentication);

        if (!isOwner(slug, userId)) {
            throw new AccessDeniedException("Nemáte oprávnenie upravovať tento kurz.");
        }

        return true;
    }

    public boolean canViewCourseDetail(String slug, Authentication authentication) {
        validateSlug(slug);

        Long userId = getUserId(authentication);

        if (isCoursePublic(slug) || isOwner(slug, userId)) {
            return true;
        }

        throw new AccessDeniedException("Nemáte oprávnenie zobraziť tento kurz.");
    }

//    nabudúce pridáme nové pravidlo: canOpenCourse(String slug, Authentication authentication)

    // ZÁKLADNÉ KONTROLY

    private boolean isOwner(String slug, Long userId) {
        if (userId == null) {
            return false;
        }

        return courseRepository.existsBySlugAndTeacherIdAndDeletedAtIsNull(slug, userId);
    }

//    pridáme aj metódu isEnrolled(String slug, Long userId)


    private boolean isCoursePublic(String slug) {
        return courseRepository.existsBySlugAndStatusAndDeletedAtIsNull(slug, CourseStatus.PUBLISHED);
    }

    // POMOCNÉ METÓDY

    private void validateSlug(String slug) {
        if (slug == null || slug.isBlank()) {
            throw new AccessDeniedException("Neplatný kurz.");
        }
    }

    private Long getUserId(Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            return null;
        }

        return principal.getId();
    }
}
