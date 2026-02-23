package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.DoctorRequest;
import com.example.medicareplus.model.Doctor;
import com.example.medicareplus.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
 
    @GetMapping
    public ResponseEntity<ApiResponse<List<Doctor>>> getAllDoctors() {
        return ResponseEntity.ok(
                ApiResponse.success("Doctors fetched",
                        doctorService.getAllDoctors())
        );
    }
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<ApiResponse<String>> deleteDoctor(
            @PathVariable Long doctorId) {

        doctorService.deleteDoctor(doctorId);

        return ResponseEntity.ok(
                ApiResponse.success("Doctor deleted successfully", null)
        );
    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<ApiResponse<Doctor>> getDoctorById(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(
                ApiResponse.success("Doctor fetched",
                        doctorService.getDoctorById(doctorId))
        );
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Doctor>> createDoctor(
            @RequestBody DoctorRequest request) {

        Doctor doctor = doctorService.createDoctor(request);

        return ResponseEntity.ok(
                ApiResponse.success("Doctor created successfully", doctor)
        );
    }
    @PutMapping("/{doctorId}")
    public ResponseEntity<ApiResponse<Doctor>> updateDoctor(
            @PathVariable Long doctorId,
            @RequestBody DoctorRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success("Doctor updated",
                        doctorService.updateDoctorProfile(doctorId, request))
        );
    }
}
