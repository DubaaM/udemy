package com.example.udemy.service;

import com.example.udemy.dto.auth.ChangePasswordForm;
import com.example.udemy.dto.auth.ProfileForm;
import com.example.udemy.exception.InvalidCurrentPasswordException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.udemy.exception.PasswordMismatchException;
import com.example.udemy.repository.RoleRepository;
import com.example.udemy.repository.UserRepository;
import com.example.udemy.dto.auth.RegistrationForm;
import com.example.udemy.entity.Role;
import com.example.udemy.entity.User;
import com.example.udemy.entity.UserProfile;
import com.example.udemy.exception.EmailAlreadyExistsException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegistrationForm form) {
        if (form.getPassword() != null && form.getConfirmPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            throw new PasswordMismatchException();
        }

        if (userRepository.existsByEmail(form.getEmail())) {
            throw new EmailAlreadyExistsException(form.getEmail());
        }

        Role studentRole = roleRepository.findByName("ROLE_STUDENT").orElseThrow(() -> new IllegalStateException("Rola ROLE_STUDENT neexistuje."));

        User user = new User();
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.getRoles().add(studentRole);

        UserProfile profile = new UserProfile();
        profile.setPhone(form.getPhone());
        profile.setUser(user);

        user.setUserProfile(profile);

        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public ProfileForm getProfileForm(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        ProfileForm form = new ProfileForm();
        form.setFirstName(user.getFirstName());
        form.setLastName(user.getLastName());
        form.setPhone(user.getUserProfile() != null ? user.getUserProfile().getPhone() : null);
        return form;
    }

    @Transactional
    public void updateProfile(String email, ProfileForm form) {
        User user = userRepository.findByEmail(email).orElseThrow();
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());

        if (user.getUserProfile() == null) {
            UserProfile profile = new UserProfile();
            profile.setUser(user);
            user.setUserProfile(profile);
        }
        user.getUserProfile().setPhone(form.getPhone());
    }

    @Transactional
    public void changePassword(String email, ChangePasswordForm form) {
        User user = userRepository.findByEmail(email).orElseThrow();

        if (!passwordEncoder.matches(form.getCurrentPassword(), user.getPassword())) {
            throw new InvalidCurrentPasswordException();
        }
        if (!form.getNewPassword().equals(form.getConfirmNewPassword())) {
            throw new PasswordMismatchException();
        }
        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
    }
}