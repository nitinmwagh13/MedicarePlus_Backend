package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.PagedResponse;
import com.example.medicareplus.dto.PatientRequest;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.*;
import com.example.medicareplus.repository.*;
import com.example.medicareplus.service.PatientService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientServiceImpl(PatientRepository patientRepository,
                              UserRepository userRepository,
                              PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= CREATE =================
    @Override
    public Patient createPatient(PatientRequest request) {

        // 1️⃣ Create User
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.PATIENT);
        user.setPhone(request.getPhone());
        user.setIsActive(true);

        Long userId = userRepository.save(user);

        // 2️⃣ Create Patient
        Patient patient = new Patient();
        patient.setUserId(userId);
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());

        // optional fields
        patient.setBloodGroup(null);
        patient.setEmergencyContact(null);

        Long patientId = patientRepository.save(patient);
        patient.setPatientId(patientId);

        return patient;
    }

    // ================= GET ALL =================
    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ================= GET BY ID =================
    @Override
    public Patient getPatientById(Long patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with id: " + patientId));
    }

    // ================= GET BY USER ID =================
    @Override
    public Patient getPatientByUserId(Long userId) {
        return patientRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with userId: " + userId));
    }

    // ================= UPDATE =================
    @Override
    public Patient updatePatientProfile(Long patientId, PatientRequest request) {

        Patient patient = getPatientById(patientId);

        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());

        patientRepository.update(patient);

        return patient;
    }

    // ================= DELETE =================
    @Override
    public void deletePatient(Long patientId) {

        Patient patient = getPatientById(patientId);

        // delete patient first
        patientRepository.delete(patientId);

        // then delete user
        userRepository.delete(patient.getUserId());
    }

    // ================= PAGINATION =================
    @Override
    public PagedResponse<Patient> getPatientsPaged(int page, int size) {

        List<Patient> allPatients = patientRepository.findAll();

        int start = page * size;
        int end = Math.min(start + size, allPatients.size());

        if (start > end) {
            start = 0;
            end = Math.min(size, allPatients.size());
        }

        List<Patient> pagedList = allPatients.subList(start, end);

        return new PagedResponse<>(
                pagedList,
                page,
                size,
                allPatients.size()
        );
    }
}