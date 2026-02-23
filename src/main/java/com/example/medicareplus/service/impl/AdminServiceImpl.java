//package com.example.medicareplus.service.impl;
//
//import com.example.medicareplus.dto.DashboardStats;
//import com.example.medicareplus.exception.ResourceNotFoundException;
//import com.example.medicareplus.model.User;
//import com.example.medicareplus.repository.*;
//import com.example.medicareplus.service.AdminService;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//@Service
//public class AdminServiceImpl implements AdminService {
//
//    private final UserRepository userRepository;
//    private final DoctorRepository doctorRepository;
//    private final PatientRepository patientRepository;
//    private final AppointmentRepository appointmentRepository;
//    private final BillingRepository billingRepository;
//
//    public AdminServiceImpl(UserRepository userRepository,
//                            DoctorRepository doctorRepository,
//                            		PatientRepository patientRepository,
//                            AppointmentRepository appointmentRepository,
//                            BillingRepository billingRepository) {
//
//        this.userRepository = userRepository;
//        this.doctorRepository = doctorRepository;
//        this.patientRepository = patientRepository;
//        this.appointmentRepository = appointmentRepository;
//        this.billingRepository = billingRepository;
//    }
//
//    @Override
//    public DashboardStats getDashboardStats() {
//
//        DashboardStats stats = new DashboardStats();
//
//        List<?> appointments = appointmentRepository.findAll();
//
//        stats.setTotalUsers(userRepository.findAll().size());
//        stats.setTotalDoctors(doctorRepository.findAll().size());
//        stats.setTotalPatients(patientRepository.findAll().size());
//        stats.setTotalAppointments(appointments.size());
//
//        long pending = appointments.stream()
//                .filter(a -> ((com.example.medicareplus.model.Appointment)a)
//                .getStatus().name().equals("PENDING"))
//                .count();
//
//        long completed = appointments.stream()
//                .filter(a -> ((com.example.medicareplus.model.Appointment)a)
//                .getStatus().name().equals("COMPLETED"))
//                .count();
//
//        long cancelled = appointments.stream()
//                .filter(a -> ((com.example.medicareplus.model.Appointment)a)
//                .getStatus().name().equals("CANCELLED"))
//                .count();
//
//        stats.setPendingAppointments(pending);
//        stats.setCompletedAppointments(completed);
//        stats.setCancelledAppointments(cancelled);
//
//        return stats;
//    }
//
//    @Override
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    @Override
//    public User toggleUserStatus(Long userId, boolean isActive) {
//
//        User user = userRepository.findById(userId)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("User not found"));
//
//        userRepository.updateStatus(userId, isActive);
//
//        user.setIsActive(isActive);
//        return user;
//    }
//
//
//}
package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.DashboardStats;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.User;
import com.example.medicareplus.repository.*;
import com.example.medicareplus.service.AdminService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillingRepository billingRepository;

    public AdminServiceImpl(UserRepository userRepository,
                            DoctorRepository doctorRepository,
                            PatientRepository patientRepository,
                            AppointmentRepository appointmentRepository,
                            BillingRepository billingRepository) {

        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.billingRepository = billingRepository;
    }

    @Override
    public DashboardStats getDashboardStats() {

        DashboardStats stats = new DashboardStats();

        // ===== TOTAL COUNTS =====
        stats.setTotalUsers(userRepository.findAll().size());
        stats.setTotalDoctors(doctorRepository.findAll().size());
        stats.setTotalPatients(patientRepository.findAll().size());

        stats.setTotalAppointments(
                appointmentRepository.countAll()
        );

        // ===== STATUS COUNTS =====
        stats.setPendingAppointments(
                appointmentRepository.countByStatus("PENDING")
        );

        stats.setCompletedAppointments(
                appointmentRepository.countByStatus("COMPLETED")
        );

        stats.setCancelledAppointments(
                appointmentRepository.countByStatus("CANCELLED")
        );

        // ===== OPTIONAL FIELDS =====
        stats.setTotalRevenue(BigDecimal.ZERO);
        stats.setPendingRevenue(BigDecimal.ZERO);
        stats.setActiveDoctors(0);

        return stats;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User toggleUserStatus(Long userId, boolean isActive) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        userRepository.updateStatus(userId, isActive);
        user.setIsActive(isActive);

        return user;
    }
}
