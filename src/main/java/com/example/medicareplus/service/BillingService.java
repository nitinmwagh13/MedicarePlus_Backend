package com.example.medicareplus.service;

import com.example.medicareplus.model.Billing;
import java.util.List;

public interface BillingService {
    Billing getBillById(Long billId);
    Billing getBillByAppointmentId(Long appointmentId);
    List<Billing> getPatientBills(Long patientId);
    List<Billing> getAllBills();
    Billing processPayment(Long billId, String paymentMethod);
}