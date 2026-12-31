package io.sol.cakelightmanagementsystem.security.repository;

import io.sol.cakelightmanagementsystem.security.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.roles r LEFT JOIN FETCH r.permissions WHERE LOWER(u.email) = LOWER(:email)")
    Optional<User> findByEmailWithRolesAndPermissions(@Param("email") String email);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT DISTINCT u FROM User u JOIN u.roles r JOIN r.permissions p WHERE p.name = 'ORDER_VIEW_ALL' AND u.status = io.sol.cakelightmanagementsystem.security.domain.UserStatus.ACTIVE")
    List<User> findStaffUsersWithOrderAuthority();
}
