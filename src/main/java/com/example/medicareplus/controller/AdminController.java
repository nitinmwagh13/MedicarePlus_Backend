
package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStats>> getDashboard() {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Dashboard data fetched",
                        adminService.getDashboardStats()
                )
        );
    } 
}
 