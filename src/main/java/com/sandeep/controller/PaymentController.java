package com.sandeep.controller;

import com.sandeep.entity.Payment;
import com.sandeep.entity.PaymentStatus;
import com.sandeep.entity.Request;
import com.sandeep.repository.PaymentRepository;
import com.sandeep.repository.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private RequestRepository requestRepository;

    @PostMapping("/pay")
    public Payment makePayment(@RequestParam Long requestId) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (req.getStatus() != com.sandeep.entity.RequestStatus.COMPLETED) {
            throw new RuntimeException("Payment can only be made after completion");
        }

        Payment payment = new Payment();
        payment.setRequest(req);
        payment.setAmount(req.getService().getBasePrice());
        payment.setPaymentStatus(PaymentStatus.SUCCESS); // For testing, mark as SUCCESS
        payment.setPaymentTime(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    @GetMapping("/all")
    public java.util.List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
