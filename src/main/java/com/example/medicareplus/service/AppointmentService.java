package com.example.medicareplus.service;

import com.example.medicareplus.dto.AppointmentRequest;
import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.model.AppointmentStatus;

import java.util.List;

public interface AppointmentService {

    // Book appointment (Patient)
    Appointment bookAppointment(Long patientId, AppointmentRequest request);

    // Get single appointment
    Appointment getAppointmentById(Long appointmentId);

    // Get all appointments (Admin)
    List<Appointment> getAllAppointments();

    // Get patient appointments
    List<Appointment> getAppointmentsByPatientId(Long patientId);

    // Get doctor appointments
    List<Appointment> getAppointmentsByDoctorId(Long doctorId);

    // Update appointment status (Doctor)
    Appointment updateStatus(Long appointmentId, AppointmentStatus status);
}