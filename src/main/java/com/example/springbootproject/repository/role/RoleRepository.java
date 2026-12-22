package com.example.springbootproject.repository.role;

import com.example.springbootproject.model.Role;
import com.example.springbootproject.model.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}
