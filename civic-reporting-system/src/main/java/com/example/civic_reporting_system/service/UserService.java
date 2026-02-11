package com.example.civic_reporting_system.service;

import com.example.civic_reporting_system.entity.User;
import com.example.civic_reporting_system.enums.Role;
import com.example.civic_reporting_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create user (Citizen / Officer / Admin)
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Get users by role
    public List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    // Get officers by department
    public List<User> getOfficersByDepartment(String departmentName) {
        return userRepository.findByRoleAndDepartmentName(Role.OFFICER, departmentName);
    }
    public boolean checkUserExists(String name, String email) {
        return userRepository.existsByNameAndEmail(name, email);
    }

    public User getUserByNameAndEmail(String name, String email) {
        return userRepository.findByNameAndEmail(name, email);
    }

}
