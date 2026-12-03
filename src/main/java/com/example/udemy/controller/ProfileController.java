
package com.example.udemy.controller;

import org.springframework.ui.Model;
import com.example.udemy.dto.auth.ChangePasswordForm;
import com.example.udemy.dto.auth.ProfileForm;
import com.example.udemy.exception.InvalidCurrentPasswordException;
import com.example.udemy.exception.PasswordMismatchException;
import com.example.udemy.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showProfile(Model model, Principal principal) {
        model.addAttribute("profileForm", userService.getProfileForm(principal.getName()));
        model.addAttribute("passwordForm", new ChangePasswordForm());
        return "profile/profile";
    }

    @PostMapping
    public String updateProfile(@Valid @ModelAttribute("profileForm") ProfileForm form,
                                BindingResult result,
                                Principal principal,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("passwordForm", new ChangePasswordForm());
            return "profile/profile";
        }

        userService.updateProfile(principal.getName(), form);
        redirectAttributes.addFlashAttribute("success", "Profil bol aktualizovaný.");
        return "redirect:/profile";
    }

    @PostMapping("/password")
    public String changePassword(@Valid @ModelAttribute("passwordForm") ChangePasswordForm form,
                                 BindingResult result,
                                 Principal principal,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (!result.hasErrors()) {
            try {
                userService.changePassword(principal.getName(), form);
                redirectAttributes.addFlashAttribute("success", "Heslo bolo zmenené.");
                return "redirect:/profile";
            } catch (InvalidCurrentPasswordException e) {
                result.rejectValue("currentPassword", "current.wrong", "Aktuálne heslo je nesprávne.");
            } catch (PasswordMismatchException e) {
                result.rejectValue("confirmNewPassword", "password.mismatch", "Heslá sa nezhodujú.");
            }
        }

        model.addAttribute("profileForm", userService.getProfileForm(principal.getName()));
        return "profile/profile";
    }
}