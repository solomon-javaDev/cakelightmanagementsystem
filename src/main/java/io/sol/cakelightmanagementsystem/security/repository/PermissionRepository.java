package io.sol.cakelightmanagementsystem.security.repository;

import io.sol.cakelightmanagementsystem.security.domain.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

    Optional<Permission> findByName(String name);
}
