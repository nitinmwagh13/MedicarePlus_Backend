package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.dto.MedicalRecordRequest;
import com.example.medicareplus.model.MedicalRecord;
import com.example.medicareplus.service.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MedicalRecord>> createRecord(
            @Valid @RequestBody MedicalRecordRequest request) {

        MedicalRecord record = medicalRecordService.createRecord(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Medical record created", record));
    }

    @GetMapping("/{recordId}")
    public ResponseEntity<ApiResponse<MedicalRecord>> getById(@PathVariable Long recordId) {
        return ResponseEntity.ok(
                ApiResponse.success("Record fetched",
                        medicalRecordService.getRecordById(recordId))
        );
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<ApiResponse<MedicalRecord>> getByAppointment(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(
                ApiResponse.success("Record fetched",
                        medicalRecordService.getRecordByAppointmentId(appointmentId))
        );
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse<List<MedicalRecord>>> getPatientHistory(@PathVariable Long patientId) {
        return ResponseEntity.ok(
                ApiResponse.success("Medical history fetched",
                        medicalRecordService.getPatientHistory(patientId))
        );
    }

    @PutMapping("/{recordId}")
    public ResponseEntity<ApiResponse<MedicalRecord>> updateRecord(
            @PathVariable Long recordId,
            @Valid @RequestBody MedicalRecordRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success("Record updated",
                        medicalRecordService.updateRecord(recordId, request))
        );
    }
}
