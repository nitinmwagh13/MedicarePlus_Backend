package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.AppointmentRequest;
import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.model.AppointmentStatus;
import com.example.medicareplus.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // ==============================
    // BOOK APPOINTMENT (PATIENT)
    // ==============================
    @PostMapping("/{patientId}")
    public ResponseEntity<ApiResponse<Appointment>> bookAppointment(
            @PathVariable Long patientId,
            @RequestBody AppointmentRequest request) {

        if (patientId == null || request.getDoctorId() == null) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid patient or doctor ID"));
        }

        Appointment appointment =
                appointmentService.bookAppointment(patientId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Appointment booked successfully", appointment));
    }

    // ==============================
    // GET ALL (ADMIN)
    // ==============================
    @GetMapping
    public ResponseEntity<ApiResponse<List<Appointment>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Appointments fetched successfully",
                        appointmentService.getAllAppointments()
                )
        );
    }

    // ==============================
    // GET BY PATIENT
    // ==============================
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse<List<Appointment>>> getByPatient(
            @PathVariable Long patientId) {

        if (patientId == null) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid patient ID"));
        }

        List<Appointment> list =
                appointmentService.getAppointmentsByPatientId(patientId);

        return ResponseEntity.ok(
                ApiResponse.success("Patient appointments fetched", list)
        );
    }

    // ==============================
    // GET BY DOCTOR
    // ==============================
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponse<List<Appointment>>> getByDoctor(
            @PathVariable Long doctorId) {

        if (doctorId == null) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid doctor ID"));
        }

        List<Appointment> list =
                appointmentService.getAppointmentsByDoctorId(doctorId);

        return ResponseEntity.ok(
                ApiResponse.success("Doctor appointments fetched", list)
        );
    }

    // ==============================
    // UPDATE STATUS (DOCTOR)
    // ==============================
    @PutMapping("/{appointmentId}/status")
    public ResponseEntity<ApiResponse<Appointment>> updateStatus(
            @PathVariable Long appointmentId,
            @RequestParam AppointmentStatus status) {

        if (appointmentId == null || status == null) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid appointment ID or status"));
        }

        Appointment updated =
                appointmentService.updateStatus(appointmentId, status);

        return ResponseEntity.ok(
                ApiResponse.success("Appointment status updated", updated)
        );
    }

    // ==============================
    // CANCEL (PATIENT)
    // ==============================
    @PutMapping("/{appointmentId}/cancel")
    public ResponseEntity<ApiResponse<Appointment>> cancel(
            @PathVariable Long appointmentId) {

        Appointment updated =
                appointmentService.updateStatus(
                        appointmentId,
                        AppointmentStatus.CANCELLED
                );

        return ResponseEntity.ok(
                ApiResponse.success("Appointment cancelled", updated)
        );
    }
}