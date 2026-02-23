

package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.model.User;
import com.example.medicareplus.service.SuperAdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/super-admin")
@CrossOrigin(origins = "*")
public class SuperAdminController {

    private final SuperAdminService superAdminService;

    public SuperAdminController(SuperAdminService superAdminService) {
        this.superAdminService = superAdminService;
    }

    // ================= CREATE ADMIN =================
    @PostMapping("/create-admin")
    public ResponseEntity<ApiResponse<User>> createAdmin(
            @RequestBody User user) {

        User created = superAdminService.createAdmin(user);

        return ResponseEntity.ok(
                ApiResponse.success("Admin created successfully", created)
        );
    }

    // ================= GET ALL USERS =================
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Users fetched successfully",
                        superAdminService.getAllUsers()
                )
        );
    }

    // ================= CHANGE ROLE =================
    @PutMapping("/change-role/{userId}")
    public ResponseEntity<ApiResponse<User>> changeRole(
            @PathVariable Long userId,
            @RequestParam String role) {

        User updated =
                superAdminService.changeUserRole(userId, role);

        return ResponseEntity.ok(
                ApiResponse.success("Role updated", updated)
        );
    }

    // ================= ACTIVATE / DEACTIVATE =================
    @PutMapping("/status/{userId}")
    public ResponseEntity<ApiResponse<User>> changeStatus(
            @PathVariable Long userId,
            @RequestParam boolean active) {

        User updated =
                superAdminService.activateDeactivateUser(userId, active);

        return ResponseEntity.ok(
                ApiResponse.success("Status updated", updated)
        );
    }// ================= DASHBOARD STATS =================
    @GetMapping("/dashboard-stats")
    public ResponseEntity<ApiResponse<DashboardStats>> getDashboardStats() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Dashboard stats fetched",
                        superAdminService.getDashboardStats()
                )
        );
    }
 // ================= SYSTEM CONTROL =================
    @PutMapping("/toggle-doctors")
    public ResponseEntity<ApiResponse<String>> toggleDoctors(
            @RequestParam boolean active) {

        superAdminService.toggleAllDoctors(active);

        return ResponseEntity.ok(
                ApiResponse.success("Doctor status updated successfully")
        );
    }
    // ================= DELETE USER =================
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable Long userId) {

        superAdminService.deleteUser(userId);

        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully")
        );
    }
}