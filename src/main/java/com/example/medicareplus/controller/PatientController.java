package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.PatientRequest;
import com.example.medicareplus.model.Patient;
import com.example.medicareplus.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ✅ CREATE PATIENT
    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> createPatient(
            @RequestBody PatientRequest request) {

        Patient patient = patientService.createPatient(request);

        return ResponseEntity.ok(
                ApiResponse.success("Patient created successfully", patient)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Patient>>> getAllPatients() {
        return ResponseEntity.ok(
                ApiResponse.success("Patients fetched",
                        patientService.getAllPatients())
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{patientId}")
    public ResponseEntity<ApiResponse<Patient>> getById(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient fetched",
                        patientService.getPatientById(patientId)
                )
        );
    }

    // ✅ GET BY USER ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<Patient>> getByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient fetched",
                        patientService.getPatientByUserId(userId)
                )
        );
    }

    // ✅ UPDATE
    @PutMapping("/{patientId}")
    public ResponseEntity<ApiResponse<Patient>> updatePatient(
            @PathVariable Long patientId,
            @RequestBody PatientRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success("Patient updated",
                        patientService.updatePatientProfile(patientId, request))
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{patientId}")
    public ResponseEntity<ApiResponse<String>> deletePatient(
            @PathVariable Long patientId) {

        patientService.deletePatient(patientId);

        return ResponseEntity.ok(
                ApiResponse.success("Patient deleted successfully", null)
        );
    }
}