package com.example.udemy.dto.course;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.example.udemy.enums.CourseStatus;

import java.math.BigDecimal;

public class CourseForm {

    private Long id;
    private String slug;

    @NotBlank(message = "Názov kurzu je povinný.")
    @Size(max = 255, message = "Názov kurzu môže mať najviac 255 znakov.")
    private String title;

    @NotBlank(message = "Popis kurzu je povinný.")
    @Size(min = 20, message = "Popis kurzu musí mať aspoň 20 znakov.")
    private String description;

    @NotNull(message = "Cena kurzu je povinná.")
    @DecimalMin(value = "0.00", message = "Cena kurzu nemôže byť záporná.")
    @Digits(integer = 8, fraction = 2, message = "Cena môže mať najviac 8 číslic a 2 desatinné miesta.")
    private BigDecimal price;

    @NotNull(message = "Stav kurzu je povinný.")
    private CourseStatus status = CourseStatus.DRAFT;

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

    // vlastná metóda
    public CourseStatus[] getStatusOptions() {
        return CourseStatus.values();
    }
}
