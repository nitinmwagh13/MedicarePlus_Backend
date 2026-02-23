package com.example.medicareplus.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class DoctorRequest {

    // ===== USER FIELDS =====
    @NotBlank
    private String fullName;

    @Email
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String phone;

    // ===== DOCTOR FIELDS =====
    @NotBlank
    private String specialization;

    @Min(0)
    private Integer experienceYears;

    @DecimalMin("0.0")
    private BigDecimal consultationFee;

    private Boolean availabilityStatus = true;

    private String bio;

    // ===== GETTERS & SETTERS =====

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }

    public Boolean getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(Boolean availabilityStatus) { this.availabilityStatus = availabilityStatus; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}