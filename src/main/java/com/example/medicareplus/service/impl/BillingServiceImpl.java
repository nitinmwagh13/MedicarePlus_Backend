//
//package com.example.medicareplus.service.impl;
//
//import com.example.medicareplus.exception.BadRequestException;
//import com.example.medicareplus.exception.ResourceNotFoundException;
//import com.example.medicareplus.model.Billing;
//import com.example.medicareplus.repository.BillingRepository;
//import com.example.medicareplus.service.BillingService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class BillingServiceImpl implements BillingService {
//
//    private final BillingRepository billingRepository;
//
//    public BillingServiceImpl(BillingRepository billingRepository) {
//        this.billingRepository = billingRepository;
//    }
//
//    // ================= GET BILL BY ID =================
//    @Override
//    public Billing getBillById(Long billId) {
//        return billingRepository.findById(billId)
//                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + billId));
//    }
//
//    // ================= GET PATIENT BILLS =================
//    @Override
//    public List<Billing> getPatientBills(Long patientId) {
//        return billingRepository.findByPatientId(patientId);
//    }
//
//    // ================= PROCESS PAYMENT =================
//    @Override
//    public Billing processPayment(Long billId, String paymentMethod) {
//
//        Billing billing = getBillById(billId);
//
//        if ("PAID".equalsIgnoreCase(billing.getPaymentStatus())) {
//            throw new BadRequestException("Bill already paid");
//        }
//
//        billingRepository.updatePaymentStatus(
//                billId,
//                "PAID",
//                paymentMethod
//        );
//
//        return getBillById(billId);
//    }
//
//	@Override
//	public Billing getBillByAppointmentId(Long appointmentId) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public List<Billing> getAllBills() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}
package com.example.medicareplus.service.impl;

import com.example.medicareplus.exception.BadRequestException;
import com.example.medicareplus.exception.ResourceNotFoundException;
import com.example.medicareplus.model.Billing;
import com.example.medicareplus.repository.BillingRepository;
import com.example.medicareplus.service.BillingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillingServiceImpl implements BillingService {

    private final BillingRepository billingRepository;

    public BillingServiceImpl(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    @Override
    public Billing getBillById(Long billId) {
        return billingRepository.findById(billId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bill not found with id: " + billId));
    }

    @Override
    public Billing getBillByAppointmentId(Long appointmentId) {
        return billingRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bill not found for appointment: " + appointmentId));
    }

    @Override
    public List<Billing> getPatientBills(Long patientId) {
        return billingRepository.findByPatientId(patientId);
    }

    @Override
    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

//    @Override
//    public Billing processPayment(Long billId, String paymentMethod) {
//
//        Billing billing = getBillById(billId);
//
//        if ("PAID".equalsIgnoreCase(billing.getPaymentStatus())) {
//            throw new BadRequestException("Bill already paid");
//        }
//
//        billingRepository.updatePaymentStatus(
//                billId,
//                "PAID",
//                paymentMethod,
//                LocalDateTime.now()
//        );
//
//        return getBillById(billId);
//   }
    @Override
    public Billing processPayment(Long billId, String paymentMethod) {

        Billing billing = getBillById(billId);

        if ("PAID".equalsIgnoreCase(billing.getPaymentStatus())) {
            throw new BadRequestException("Bill already paid");
        }

        billingRepository.updatePaymentStatus(
                billId,
                "PAID",
                paymentMethod,
                java.time.LocalDateTime.now()
        );

        return getBillById(billId);
    }

}