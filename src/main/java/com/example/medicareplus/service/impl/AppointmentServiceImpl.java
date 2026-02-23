package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.AppointmentRequest;
import com.example.medicareplus.exception.BadRequestException;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.*;
import com.example.medicareplus.repository.AppointmentRepository;
import com.example.medicareplus.repository.DoctorRepository;
import com.example.medicareplus.repository.PatientRepository;
import com.example.medicareplus.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientRepository patientRepository,
                                  DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Appointment bookAppointment(Long patientId, AppointmentRequest request) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new BadRequestException("Patient not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Appointment appointment = new Appointment();
        appointment.setPatientId(patient.getPatientId());
        appointment.setDoctorId(doctor.getDoctorId());
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setStatus(AppointmentStatus.PENDING);

        Long id = appointmentRepository.save(appointment);

        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
    }

    @Override
    public Appointment getAppointmentById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

//    @Override
//    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
//        return appointmentRepository.findAll()
//                .stream()
//                .filter(a -> a.getPatientId().equals(patientId))
//                .toList();
//    }
//
//    @Override
//    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
//        return appointmentRepository.findAll()
//                .stream()
//                .filter(a -> a.getDoctorId().equals(doctorId))
//                .toList();
//    }
    @Override
    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    @Override
    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    @Override
    public Appointment updateStatus(Long appointmentId,
                                    AppointmentStatus status) {

        Appointment appointment = getAppointmentById(appointmentId);

        appointmentRepository.updateStatus(appointmentId, status.name());

        return getAppointmentById(appointmentId);
    }
}