
package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.model.Billing;
import com.example.medicareplus.service.BillingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin(origins = "*")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    // ================= GET ALL =================
    @GetMapping
    public ApiResponse<List<Billing>> getAllBills() {
        return ApiResponse.success(
                "All bills fetched",
                billingService.getAllBills()
        );
    }

    // ================= GET BY PATIENT =================
    @GetMapping("/patient/{patientId}")
    public ApiResponse<List<Billing>> getPatientBills(
            @PathVariable Long patientId) {

        return ApiResponse.success(
                "Patient bills fetched",
                billingService.getPatientBills(patientId)
        );
    }

    // ================= PAY BILL =================
    @PatchMapping("/{billId}/pay")
    public ApiResponse<Billing> processPayment(
            @PathVariable Long billId,
            @RequestParam(defaultValue = "CASH") String paymentMethod) {

        Billing paid = billingService.processPayment(billId, paymentMethod);

        return ApiResponse.success("Payment successful", paid);
    }
}