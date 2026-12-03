package com.example.udemy.repository;

import com.example.udemy.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);   // use your enum type here if Role.name is an enum
}