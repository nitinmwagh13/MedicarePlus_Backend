package com.example.medicareplus.service.impl;

import com.example.medicareplus.dto.MedicalRecordRequest;
import com.example.medicareplus.exception.BadRequestException;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.model.AppointmentStatus;
import com.example.medicareplus.model.MedicalRecord;
import com.example.medicareplus.repository.AppointmentRepository;
import com.example.medicareplus.repository.MedicalRecordRepository;
import com.example.medicareplus.service.MedicalRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;

    public MedicalRecordServiceImpl(MedicalRecordRepository medicalRecordRepository,
                                    AppointmentRepository appointmentRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public MedicalRecord createRecord(MedicalRecordRequest request) {

        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Appointment", request.getAppointmentId()));

        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new BadRequestException("Only COMPLETED appointments allowed.");
        }

        if (medicalRecordRepository.existsByAppointmentId(request.getAppointmentId())) {
            throw new BadRequestException("Record already exists.");
        }

        MedicalRecord record = new MedicalRecord();
        record.setAppointmentId(request.getAppointmentId());
        record.setDiagnosis(request.getDiagnosis());
        record.setPrescription(request.getPrescription());
        record.setNotes(request.getNotes());
        record.setFollowUpDate(request.getFollowUpDate());

        Long id = medicalRecordRepository.save(record);

        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord", id));
    }

    @Override
    public MedicalRecord getRecordById(Long recordId) {
        return medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord", recordId));
    }

    @Override
    public MedicalRecord getRecordByAppointmentId(Long appointmentId) {
        return medicalRecordRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord not found"));
    }

    @Override
    public List<MedicalRecord> getPatientHistory(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    @Override
    public List<MedicalRecord> getDoctorRecords(Long doctorId) {
        return medicalRecordRepository.findByDoctorId(doctorId);
    }

    @Override
    public MedicalRecord updateRecord(Long recordId, MedicalRecordRequest request) {

        MedicalRecord record = getRecordById(recordId);

        record.setDiagnosis(request.getDiagnosis());
        record.setPrescription(request.getPrescription());
        record.setNotes(request.getNotes());
        record.setFollowUpDate(request.getFollowUpDate());

        medicalRecordRepository.update(record);

        return getRecordById(recordId);
    }
}
