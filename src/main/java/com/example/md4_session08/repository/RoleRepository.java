package com.example.md4_session08.repository;

import com.example.md4_session08.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository <Role, Long> {
    Role findByRoleName(String roleName);
}
