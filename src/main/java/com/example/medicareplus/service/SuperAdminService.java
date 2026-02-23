package com.example.medicareplus.service;
import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.model.User;
import java.util.List;

public interface SuperAdminService {

    User createAdmin(User user);
    DashboardStats getDashboardStats();
    List<User> getAllUsers();

    User changeUserRole(Long userId, String role);
    void toggleAllDoctors(boolean active);
    User activateDeactivateUser(Long userId, boolean active);

    void deleteUser(Long userId);
    
}