package com.example.udemy.dto.auth;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;


public class ProfileForm {

    @NotBlank(message = "Meno je povinné.")
    private String firstName;

    @NotBlank(message = "Priezvisko je povinné.")
    private String lastName;

    @NotBlank(message = "Telefónne číslo je povinné.")
    @Pattern(regexp = "^\\+421[0-9]{9}$", message = "Telefónne číslo musí byť presne vo formáte +421xxxxxxxxx.")
    private String phone;


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
