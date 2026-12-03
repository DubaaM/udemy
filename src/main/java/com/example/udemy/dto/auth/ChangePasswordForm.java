package com.example.udemy.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordForm {

    @NotBlank(message = "Aktuálne heslo je povinné.")
    private String currentPassword;

    @NotBlank(message = "Nové heslo je povinné.")
    @Size(min = 8, message = "Heslo musí mať aspoň 8 znakov.")
    private String newPassword;

    @NotBlank(message = "Potvrdenie hesla je povinné.")
    private String confirmNewPassword;

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getConfirmNewPassword() {
        return confirmNewPassword;
    }

    public void setConfirmNewPassword(String confirmNewPassword) {
        this.confirmNewPassword = confirmNewPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
