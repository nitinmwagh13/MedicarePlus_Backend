package com.example.medicareplus.service;

import com.example.medicareplus.dto.DoctorRequest;
import com.example.medicareplus.dto.PagedResponse;
import com.example.medicareplus.model.Doctor;
import java.util.List;

public interface DoctorService {
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long doctorId);
    Doctor getDoctorByUserId(Long userId);
    void deleteDoctor(Long doctorId);
    List<Doctor> getAvailableDoctors();
    Doctor createDoctor(DoctorRequest request);
    List<Doctor> searchDoctors(String specialization, Boolean available);
    Doctor updateDoctorProfile(Long doctorId, DoctorRequest request);
    Doctor updateAvailability(Long doctorId, boolean status);
    PagedResponse<Doctor> getDoctorsPaged(int page, int size);
}