package com.example.civic_reporting_system.controller;

import com.example.civic_reporting_system.entity.User;
import com.example.civic_reporting_system.enums.Role;
import com.example.civic_reporting_system.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ===================== CREATE =====================

    // Create user (Citizen / Officer / Admin)
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // ===================== READ =====================

    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Get users by role (CITIZEN / OFFICER / ADMIN)
    @GetMapping("/role/{role}")
    public List<User> getUsersByRole(@PathVariable Role role) {
        return userService.getUsersByRole(role);
    }

    // Get officers by department (ELECTRICITY / WATER / ROAD)
    @GetMapping("/officers/{departmentName}")
    public List<User> getOfficersByDepartment(@PathVariable String departmentName) {
        return userService.getOfficersByDepartment(departmentName);
    }

    // ===================== CHECK USER =====================

    // Check whether user exists by name & email
    @GetMapping("/check")
    public Map<String, Boolean> checkUserExists(
            @RequestParam String name,
            @RequestParam String email
    ) {
        boolean exists = userService.checkUserExists(name, email);
        Map<String, Boolean> response = new HashMap<>();
        response.put("exists", exists);
        return response;
    }

    // Get user (or ID) by name & email
    @GetMapping("/getByNameEmail")
    public Map<String, Object> getUserByNameAndEmail(
            @RequestParam String name,
            @RequestParam String email
    ) {
        User user = userService.getUserByNameAndEmail(name, email);
        Map<String, Object> response = new HashMap<>();
        if(user != null) {
            response.put("exists", true);
            response.put("userId", user.getId());
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole());
            response.put("departmentName", user.getDepartmentName());
        } else {
            response.put("exists", false);
        }
        return response;
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        User existing = userService.getUserById(id);

        // Update fields from payload
        if (payload.containsKey("name")) existing.setName((String) payload.get("name"));
        if (payload.containsKey("email")) existing.setEmail((String) payload.get("email"));
        if (payload.containsKey("departmentName")) existing.setDepartmentName((String) payload.get("departmentName"));

        // Always preserve role (do not let it be null)
        // If frontend sends role, use it; else keep existing
        if (payload.containsKey("role")) {
            existing.setRole(Role.valueOf((String) payload.get("role")));
        }

        return userService.createUser(existing); // save updated user
    }


}
