package com.example.civic_reporting_system.repository;

import com.example.civic_reporting_system.entity.User;
import com.example.civic_reporting_system.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Get users by role (CITIZEN / OFFICER / ADMIN)
    List<User> findByRole(Role role);

    // Get officers by department name
    List<User> findByRoleAndDepartmentName(Role role, String departmentName);

    // Find user by email
    User findByEmail(String email);

    boolean existsByNameAndEmail(String name, String email);

    User findByNameAndEmail(String name, String email);
}
