package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.Role;
import com.example.medicareplus.model.User;
import com.example.medicareplus.repository.AdminRepository;
import com.example.medicareplus.repository.AppointmentRepository;
import com.example.medicareplus.repository.BillingRepository;
import com.example.medicareplus.repository.UserRepository;
import com.example.medicareplus.service.SuperAdminService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuperAdminServiceImpl implements SuperAdminService {
	private final BillingRepository billingRepository;
	private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public SuperAdminServiceImpl(UserRepository userRepository,
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            BillingRepository billingRepository,
            AppointmentRepository appointmentRepository) {
this.userRepository = userRepository;
this.adminRepository = adminRepository;
this.passwordEncoder = passwordEncoder;
this.billingRepository = billingRepository;
this.appointmentRepository = appointmentRepository;
}
    // ================= CREATE ADMIN =================
    @Override
    public User createAdmin(User user) {

        // ✅ ENCODE PASSWORD (VERY IMPORTANT)
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole(Role.ADMIN);
        user.setIsActive(true);

        Long userId = userRepository.save(user);
        user.setUserId(userId);

        // Insert into admins table
        adminRepository.save(userId);

        return user;
    }
    @Override
    public void toggleAllDoctors(boolean active) {
        userRepository.updateAllDoctorsStatus(active);
    }

    // ================= GET ALL USERS =================
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    
    @Override
    public DashboardStats getDashboardStats() {

        DashboardStats stats = new DashboardStats();

        stats.setTotalUsers(userRepository.countAllUsers());
        stats.setTotalDoctors(userRepository.countByRole("DOCTOR"));
        stats.setTotalPatients(userRepository.countByRole("PATIENT"));
        stats.setTotalAppointments(appointmentRepository.countAll());

        stats.setPendingAppointments(
                appointmentRepository.countByStatus("PENDING"));

        stats.setCompletedAppointments(
                appointmentRepository.countByStatus("COMPLETED"));

        stats.setCancelledAppointments(
                appointmentRepository.countByStatus("CANCELLED"));

        stats.setTotalRevenue(billingRepository.getTotalBillingAmount());

        return stats;
    }
    // ================= CHANGE ROLE =================
    @Override
    public User changeUserRole(Long userId, String role) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        userRepository.updateRole(userId, role);

        user.setRole(Role.valueOf(role));
        return user;
    }

    // ================= ACTIVATE / DEACTIVATE =================
    @Override
    public User activateDeactivateUser(Long userId, boolean active) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        userRepository.updateStatus(userId, active);

        user.setIsActive(active);
        return user;
    }

    // ================= DELETE USER =================
    @Override
    public void deleteUser(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // 🔥 FIRST delete from admins table
        adminRepository.deleteByUserId(userId);

        // 🔥 THEN delete from users table
        userRepository.delete(userId);
    }
}