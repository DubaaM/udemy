package com.example.udemy.enums;

public enum CourseStatus {
    DRAFT("Koncept", "status-draft"),
    PUBLISHED("Publikovaný", "status-published"),
    ARCHIVED("Archivovaný", "status-archived");

    private final String label;
    private final String badgeClass;

    CourseStatus(String label, String badgeClass) {
        this.label = label;
        this.badgeClass = badgeClass;
    }

    public String getLabel() {
        return label;
    }

    public String getBadgeClass() {
        return badgeClass;
    }
}
