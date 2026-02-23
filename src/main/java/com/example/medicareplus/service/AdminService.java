package com.example.medicareplus.service;

import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.model.User;
import java.util.List;

public interface AdminService {
    DashboardStats getDashboardStats();
    List<User> getAllUsers();
    User toggleUserStatus(Long userId, boolean isActive);
}