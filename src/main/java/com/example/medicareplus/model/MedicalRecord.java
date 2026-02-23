package com.example.medicareplus.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MedicalRecord {

    private Long recordId;
    private Long appointmentId;
    private String diagnosis;
    private String prescription;
    private String notes;
    private LocalDate followUpDate;
    private LocalDateTime createdAt;

    // Default constructor (IMPORTANT)
    public MedicalRecord() {
    }

    // Getters & Setters

    public Long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDate getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
