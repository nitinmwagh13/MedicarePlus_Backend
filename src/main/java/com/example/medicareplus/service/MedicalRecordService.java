package com.example.medicareplus.service;

import com.example.medicareplus.dto.MedicalRecordRequest;
import com.example.medicareplus.model.MedicalRecord;
import java.util.List;

public interface MedicalRecordService {
    MedicalRecord createRecord(MedicalRecordRequest request);
    MedicalRecord getRecordById(Long recordId);
    MedicalRecord getRecordByAppointmentId(Long appointmentId);
    List<MedicalRecord> getPatientHistory(Long patientId);
    List<MedicalRecord> getDoctorRecords(Long doctorId);
    MedicalRecord updateRecord(Long recordId, MedicalRecordRequest request);
}