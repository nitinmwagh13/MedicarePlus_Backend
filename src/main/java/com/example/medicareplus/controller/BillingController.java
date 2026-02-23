package com.example.medicareplus.controller;

import com.example.medicareplus.dto.ApiResponse;
import com.example.medicareplus.model.Billing;
import com.example.medicareplus.service.BillingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Billing>>> getAllBills() {
        return ResponseEntity.ok(
                ApiResponse.success("Bills fetched", billingService.getAllBills())
        );
    }

    @GetMapping("/{billId}")
    public ResponseEntity<ApiResponse<Billing>> getBillById(@PathVariable Long billId) {
        return ResponseEntity.ok(
                ApiResponse.success("Bill fetched", billingService.getBillById(billId))
        );
    }
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse<List<Billing>>> getPatientBills(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient bills fetched",
                        billingService.getPatientBills(patientId)
                )
        );
    }
    @PatchMapping("/{billId}/pay")
    public ResponseEntity<ApiResponse<Billing>> processPayment(
            @PathVariable Long billId,
            @RequestParam(defaultValue = "CASH") String paymentMethod) {

        Billing paid = billingService.processPayment(billId, paymentMethod);

        return ResponseEntity.ok(
                ApiResponse.success("Payment processed", paid)
        );
    }
}
