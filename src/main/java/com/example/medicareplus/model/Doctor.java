package com.example.medicareplus.model;

import java.math.BigDecimal;

public class Doctor {

    private Long doctorId;
    private Long userId;
    private String specialization;
    private Integer experienceYears;
    private BigDecimal consultationFee;
    private Boolean availabilityStatus;
    private String bio;

    private String fullName;
    private String email;
    private String phone;

    public Doctor() {}

    public Doctor(Long doctorId, Long userId, String specialization,
                  Integer experienceYears, BigDecimal consultationFee,
                  Boolean availabilityStatus, String bio,
                  String fullName, String email, String phone) {
        this.doctorId = doctorId;
        this.userId = userId;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.availabilityStatus = availabilityStatus;
        this.bio = bio;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

	public Long getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Long doctorId) {
		this.doctorId = doctorId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public Integer getExperienceYears() {
		return experienceYears;
	}

	public void setExperienceYears(Integer experienceYears) {
		this.experienceYears = experienceYears;
	}

	public BigDecimal getConsultationFee() {
		return consultationFee;
	}

	public void setConsultationFee(BigDecimal consultationFee) {
		this.consultationFee = consultationFee;
	}

	public Boolean getAvailabilityStatus() {
		return availabilityStatus;
	}

	public void setAvailabilityStatus(Boolean availabilityStatus) {
		this.availabilityStatus = availabilityStatus;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

    
}
