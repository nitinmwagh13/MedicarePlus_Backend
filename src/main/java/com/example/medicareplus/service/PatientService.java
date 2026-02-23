package com.example.medicareplus.service;

import com.example.medicareplus.dto.PagedResponse;
import com.example.medicareplus.dto.PatientRequest;
import com.example.medicareplus.model.Patient;

import java.util.List;

public interface PatientService {

    Patient createPatient(PatientRequest request);

    List<Patient> getAllPatients();

    Patient getPatientById(Long patientId);

    Patient getPatientByUserId(Long userId);

    Patient updatePatientProfile(Long patientId, PatientRequest request);

    void deletePatient(Long patientId);

    PagedResponse<Patient> getPatientsPaged(int page, int size);
}