package com.example.nsbm_student_hub.repository;

import com.example.nsbm_student_hub.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
