package com.example.medicareplus.service.impl;

import com.example.medicareplus.config.JwtUtil;
import com.example.medicareplus.dto.AuthResponse;
import com.example.medicareplus.dto.LoginRequest;
import com.example.medicareplus.dto.RegisterRequest;
import com.example.medicareplus.exception.BadRequestException;
import com.example.medicareplus.model.Doctor;
import com.example.medicareplus.model.Patient;
import com.example.medicareplus.model.Role;
import com.example.medicareplus.model.User;
import com.example.medicareplus.repository.DoctorRepository;
import com.example.medicareplus.repository.PatientRepository;
import com.example.medicareplus.repository.UserRepository;
import com.example.medicareplus.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log =
            LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           DoctorRepository doctorRepository,
                           PatientRepository patientRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {

        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already registered");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setPhone(request.getPhone());
        user.setIsActive(true);

        Long userId = userRepository.save(user);
        user.setUserId(userId);

        // Create profile
        if (request.getRole() == Role.DOCTOR) {

            Doctor doctor = new Doctor();
            doctor.setUserId(userId);
            doctor.setSpecialization("General Practice");
            doctor.setExperienceYears(0);
            doctor.setConsultationFee(BigDecimal.ZERO);
            doctor.setAvailabilityStatus(true);

            doctorRepository.save(doctor);
            log.info("Doctor profile created for user: {}", userId);

        } else if (request.getRole() == Role.PATIENT) {

            Patient patient = new Patient();
            patient.setUserId(userId);

            patientRepository.save(patient);
            log.info("Patient profile created for user: {}", userId);
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name(),
                userId
        );

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setUserId(userId);
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BadRequestException("Invalid email or password"));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new BadRequestException("Account is deactivated");
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new BadRequestException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name(),
                user.getUserId()
        );

        log.info("User logged in: {}", user.getEmail());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setUserId(user.getUserId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }
}
