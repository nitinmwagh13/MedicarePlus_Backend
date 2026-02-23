package com.example.medicareplus.dto;

import java.math.BigDecimal;

public class DashboardStats {

    private long totalUsers;
    private long totalDoctors;
    private long totalPatients;
    private long totalAppointments;
    private long pendingAppointments;
    private long completedAppointments;
    private long cancelledAppointments;
    private BigDecimal totalRevenue;
    private BigDecimal pendingRevenue;
    private long activeDoctors;

    public long getTotalUsers() {
		return totalUsers;
	}

	public void setTotalUsers(long totalUsers) {
		this.totalUsers = totalUsers;
	}

	public long getTotalDoctors() {
		return totalDoctors;
	}

	public void setTotalDoctors(long totalDoctors) {
		this.totalDoctors = totalDoctors;
	}

	public long getTotalPatients() {
		return totalPatients;
	}

	public void setTotalPatients(long totalPatients) {
		this.totalPatients = totalPatients;
	}

	public long getTotalAppointments() {
		return totalAppointments;
	}

	public void setTotalAppointments(long totalAppointments) {
		this.totalAppointments = totalAppointments;
	}

	public long getPendingAppointments() {
		return pendingAppointments;
	}

	public void setPendingAppointments(long pendingAppointments) {
		this.pendingAppointments = pendingAppointments;
	}

	public long getCompletedAppointments() {
		return completedAppointments;
	}

	public void setCompletedAppointments(long completedAppointments) {
		this.completedAppointments = completedAppointments;
	}

	public long getCancelledAppointments() {
		return cancelledAppointments;
	}

	public void setCancelledAppointments(long cancelledAppointments) {
		this.cancelledAppointments = cancelledAppointments;
	}

	public BigDecimal getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(BigDecimal totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

	public BigDecimal getPendingRevenue() {
		return pendingRevenue;
	}

	public void setPendingRevenue(BigDecimal pendingRevenue) {
		this.pendingRevenue = pendingRevenue;
	}

	public long getActiveDoctors() {
		return activeDoctors;
	}

	public void setActiveDoctors(long activeDoctors) {
		this.activeDoctors = activeDoctors;
	}

	public DashboardStats() {
    }

    // generate ALL getters & setters
}
