package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.DoctorRequest;
import com.example.medicareplus.dto.PagedResponse;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.*;
import com.example.medicareplus.repository.*;
import com.example.medicareplus.service.DoctorService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorServiceImpl(DoctorRepository doctorRepository,
                             UserRepository userRepository,
                             PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= CREATE =================
    @Override
    public Doctor createDoctor(DoctorRequest request) {

        // Create User
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.DOCTOR);
        user.setPhone(request.getPhone());
        user.setIsActive(true);

        Long userId = userRepository.save(user);

        // Create Doctor
        Doctor doctor = new Doctor();
        doctor.setUserId(userId);
        doctor.setSpecialization(request.getSpecialization());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setAvailabilityStatus(true);
        doctor.setBio(request.getBio());

        Long doctorId = doctorRepository.save(doctor);
        doctor.setDoctorId(doctorId);

        return doctor;
    }

    // ================= DELETE =================
    @Override
    public void deleteDoctor(Long doctorId) {

        Doctor doctor = getDoctorById(doctorId);

        // delete doctor table
        doctorRepository.delete(doctorId);

        // delete user table
        userRepository.delete(doctor.getUserId());
    }

    // ================= GET ALL =================
    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // ================= GET BY ID =================
    @Override
    public Doctor getDoctorById(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found"));
    }

    // ================= UPDATE =================
    @Override
    public Doctor updateDoctorProfile(Long doctorId, DoctorRequest request) {

        Doctor doctor = getDoctorById(doctorId);

        doctor.setSpecialization(request.getSpecialization());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setAvailabilityStatus(request.getAvailabilityStatus());
        doctor.setBio(request.getBio());

        doctorRepository.update(doctor);

        return doctor;
    }

	@Override
	public Doctor getDoctorByUserId(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Doctor> getAvailableDoctors() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Doctor> searchDoctors(String specialization, Boolean available) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Doctor updateAvailability(Long doctorId, boolean status) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PagedResponse<Doctor> getDoctorsPaged(int page, int size) {
		// TODO Auto-generated method stub
		return null;
	}
}