////package com.sandeep.controller;
////
////import com.sandeep.dto.UpdateStatusRequest;
////import com.sandeep.entity.Payment;
////import com.sandeep.entity.PaymentStatus;
////import com.sandeep.entity.Request;
////import com.sandeep.entity.RequestStatus;
////import com.sandeep.repository.PaymentRepository;
////import com.sandeep.repository.RequestRepository;
////import com.sandeep.repository.ServiceRepository;
////import com.sandeep.repository.UserRepository;
////import com.sandeep.service.MailService;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.web.bind.annotation.*;
////import java.time.LocalDateTime;
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/requests")
////public class RequestController {
////
////    @Autowired
////    private RequestRepository requestRepository;
////
////    @Autowired
////    private UserRepository userRepository;
////
////    @Autowired
////    private ServiceRepository serviceRepository;
////
////    @Autowired
////    private PaymentRepository paymentRepository;
////
////    @Autowired
////    private MailService mailService;
////
////
////    // Book a service
//////    @PostMapping("/book")
//////    public Request bookService(@RequestParam Long customerId,
//////                               @RequestParam Long serviceId,
//////                               @RequestParam Long providerId) {
//////        Request req = new Request();
//////        req.setCustomer(userRepository.findById(customerId).orElseThrow());
//////        req.setProvider(userRepository.findById(providerId).orElseThrow());
//////        req.setService(serviceRepository.findById(serviceId).orElseThrow());
//////        req.setStatus(RequestStatus.REQUESTED);
//////        req.setRequestTime(LocalDateTime.now());
//////        return requestRepository.save(req);
//////    }
////    @PostMapping("/book")
////    public Request bookService(@RequestParam Long customerId,
////                               @RequestParam Long serviceId,
////                               @RequestParam Long providerId) {
////
////        Request req = new Request();
////        req.setCustomer(userRepository.findById(customerId).orElseThrow());
////        req.setProvider(userRepository.findById(providerId).orElseThrow());
////        req.setService(serviceRepository.findById(serviceId).orElseThrow());
////        req.setStatus(RequestStatus.REQUESTED);
////        req.setRequestTime(LocalDateTime.now());
////
////        // Save booking first
////        Request savedRequest = requestRepository.save(req);
////
////        // 🔹 Send emails
////        mailService.sendEmail(savedRequest.getCustomer().getEmail(),
////                "Booking Confirmed",
////                "Your booking for " + savedRequest.getService().getServiceType() + " is confirmed.");
////
////        mailService.sendEmail(savedRequest.getProvider().getEmail(),
////                "New Job Assigned",
////                "You have a new job: " + savedRequest.getService().getServiceType() +
////                        " for " + savedRequest.getCustomer().getName());
////
////        return savedRequest;
////    }
////
////
////    @PutMapping("/updateStatus")
////    public Request updateRequestStatus(@RequestBody UpdateStatusRequest request) {
////        Request req = requestRepository.findById(request.getRequestId())
////                .orElseThrow(() -> new RuntimeException("Request not found"));
////
////        req.setStatus(request.getStatus());
////
////        if (request.getStatus() == RequestStatus.COMPLETED) {
////            req.setCompletionTime(LocalDateTime.now());
////        }
////
////        return requestRepository.save(req);
////    }
////    @PutMapping("/completeAndPay")
////    public Payment completeAndPay(@RequestParam Long requestId) {
////        Request req = requestRepository.findById(requestId)
////                .orElseThrow(() -> new RuntimeException("Request not found"));
////
////        // Complete request
////        req.setStatus(RequestStatus.COMPLETED);
////        req.setCompletionTime(LocalDateTime.now());
////        requestRepository.save(req);
////
////        // Make payment
////        Payment payment = new Payment();
////        payment.setRequest(req);
////        payment.setAmount(req.getService().getBasePrice());
////        payment.setPaymentStatus(PaymentStatus.SUCCESS);
////        payment.setPaymentTime(LocalDateTime.now());
////
////        return paymentRepository.save(payment);
////    }
////
////
////    // Get all requests
////    @GetMapping("/all")
////    public List<Request> getAllRequests() {
////        return requestRepository.findAll();
////    }
////}
//package com.sandeep.controller;
//
//import com.sandeep.dto.UpdateStatusRequest;
//import com.sandeep.entity.Payment;
//import com.sandeep.entity.PaymentStatus;
//import com.sandeep.entity.Request;
//import com.sandeep.entity.RequestStatus;
//import com.sandeep.repository.PaymentRepository;
//import com.sandeep.repository.RequestRepository;
//import com.sandeep.repository.ServiceRepository;
//import com.sandeep.repository.UserRepository;
//import com.sandeep.service.MailService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/requests")
//public class RequestController {
//
//    @Autowired
//    private RequestRepository requestRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private ServiceRepository serviceRepository;
//
//    @Autowired
//    private PaymentRepository paymentRepository;
//
//    @Autowired
//    private MailService mailService;
//
//
//    // 🔹 Book a service with scheduled time
//    @PostMapping("/book")
//    public Request bookService(@RequestParam Long customerId,
//                               @RequestParam Long serviceId,
//                               @RequestParam Long providerId,
//                               @RequestParam String scheduledTime) {
//
//        Request req = new Request();
//        req.setCustomer(userRepository.findById(customerId).orElseThrow());
//        req.setProvider(userRepository.findById(providerId).orElseThrow());
//        req.setService(serviceRepository.findById(serviceId).orElseThrow());
//        req.setStatus(RequestStatus.REQUESTED);
//        req.setRequestTime(LocalDateTime.now());
//        req.setScheduledTime(LocalDateTime.parse(scheduledTime)); // ⬅️ save user-provided timing
//
//        // Save booking
//        Request savedRequest = requestRepository.save(req);
//
//        // 🔹 Send booking emails
//        mailService.sendEmail(savedRequest.getCustomer().getEmail(),
//                "Booking Confirmed",
//                "Your booking for " + savedRequest.getService().getServiceType() +
//                        " is confirmed at " + savedRequest.getScheduledTime() + ".");
//
//        mailService.sendEmail(savedRequest.getProvider().getEmail(),
//                "New Job Assigned",
//                "You have a new job: " + savedRequest.getService().getServiceType() +
//                        " for " + savedRequest.getCustomer().getName() +
//                        " scheduled at " + savedRequest.getScheduledTime());
//
//        return savedRequest;
//    }
//
//
//    // 🔹 Update request status and notify customer
//    @PutMapping("/updateStatus")
//    public Request updateRequestStatus(@RequestBody UpdateStatusRequest request) {
//        Request req = requestRepository.findById(request.getRequestId())
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        req.setStatus(request.getStatus());
//
//        if (request.getStatus() == RequestStatus.ACCEPTED) {
//            mailService.sendEmail(req.getCustomer().getEmail(),
//                    "Service Accepted",
//                    "Your request for " + req.getService().getServiceType() +
//                            " has been accepted. Scheduled at " + req.getScheduledTime());
//        }
//
//        if (request.getStatus() == RequestStatus.COMPLETED) {
//            req.setCompletionTime(LocalDateTime.now());
//            mailService.sendEmail(req.getCustomer().getEmail(),
//                    "Service Completed",
//                    "Your service " + req.getService().getServiceType() +
//                            " has been completed. Please proceed with payment.");
//        }
//
//        return requestRepository.save(req);
//    }
//
//
//    // 🔹 Complete request + Payment + Emails
//    @PutMapping("/completeAndPay")
//    public Payment completeAndPay(@RequestParam Long requestId) {
//        Request req = requestRepository.findById(requestId)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        // Complete request
//        req.setStatus(RequestStatus.COMPLETED);
//        req.setCompletionTime(LocalDateTime.now());
//        requestRepository.save(req);
//
//        // Make payment
//        Payment payment = new Payment();
//        payment.setRequest(req);
//        payment.setAmount(req.getService().getBasePrice());
//        payment.setPaymentStatus(PaymentStatus.SUCCESS);
//        payment.setPaymentTime(LocalDateTime.now());
//
//        // Generate transactionId
//        payment.setTransactionId("TXN-" + System.currentTimeMillis());
//
//        Payment savedPayment = paymentRepository.save(payment);
//
//        // 🔹 Payment emails
//        mailService.sendEmail(req.getCustomer().getEmail(),
//                "Payment Successful",
//                "Payment of Rs." + payment.getAmount() +
//                        " completed successfully. Transaction ID: " + payment.getTransactionId());
//
//        mailService.sendEmail(req.getProvider().getEmail(),
//                "Payment Received",
//                "Customer has paid Rs." + payment.getAmount() +
//                        " for service " + req.getService().getServiceType() +
//                        ". Transaction ID: " + payment.getTransactionId());
//
//        return savedPayment;
//    }
//
//
//    // Get all requests
//    @GetMapping("/all")
//    public List<Request> getAllRequests() {
//        return requestRepository.findAll();
//    }
//}
package com.sandeep.controller;

import com.sandeep.dto.BookRequestDto;
import com.sandeep.dto.UpdateStatusRequest;
import com.sandeep.entity.Payment;
import com.sandeep.entity.PaymentStatus;
import com.sandeep.entity.Request;
import com.sandeep.entity.RequestStatus;
import com.sandeep.repository.PaymentRepository;
import com.sandeep.repository.RequestRepository;
import com.sandeep.repository.ServiceRepository;
import com.sandeep.repository.UserRepository;
import com.sandeep.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private MailService mailService;

    // 🔹 Book a service with scheduled time
    @PostMapping("/book")
    public Request bookService(@RequestBody BookRequestDto dto) {
        Request req = new Request();
        req.setCustomer(userRepository.findById(dto.getCustomerId()).orElseThrow());
        req.setProvider(userRepository.findById(dto.getProviderId()).orElseThrow());
        req.setService(serviceRepository.findById(dto.getServiceId()).orElseThrow());
        req.setStatus(RequestStatus.REQUESTED);
        req.setRequestTime(LocalDateTime.now());
        req.setScheduledTime(dto.getScheduledTime() != null ? dto.getScheduledTime() : LocalDateTime.now());

        Request savedRequest = requestRepository.save(req);

        // Send booking emails
        mailService.sendEmail(savedRequest.getCustomer().getEmail(),
                "Booking Confirmed",
                "Your booking for " + savedRequest.getService().getServiceType() +
                        " is scheduled at " + savedRequest.getScheduledTime());

        mailService.sendEmail(savedRequest.getProvider().getEmail(),
                "New Job Assigned",
                "You have a new job: " + savedRequest.getService().getServiceType() +
                        " for " + savedRequest.getCustomer().getName() +
                        " scheduled at " + savedRequest.getScheduledTime());

        return savedRequest;
    }

    // 🔹 Update request status and notify customer
    @PutMapping("/updateStatus")
    public Request updateRequestStatus(@RequestBody UpdateStatusRequest request) {
        Request req = requestRepository.findById(request.getRequestId())
                .orElseThrow(() -> new RuntimeException("Request not found"));

        req.setStatus(request.getStatus());

        if (request.getStatus() == RequestStatus.ACCEPTED) {
            mailService.sendEmail(req.getCustomer().getEmail(),
                    "Service Accepted",
                    "Your request for " + req.getService().getServiceType() +
                            " has been accepted. Scheduled at " + req.getScheduledTime());
        }

        if (request.getStatus() == RequestStatus.COMPLETED) {
            req.setCompletionTime(LocalDateTime.now());
            mailService.sendEmail(req.getCustomer().getEmail(),
                    "Service Completed",
                    "Your service " + req.getService().getServiceType() +
                            " has been completed. Please proceed with payment.");
        }

        return requestRepository.save(req);
    }

    // 🔹 Complete request + Payment + Emails
    @PutMapping("/completeAndPay")
    public Payment completeAndPay(@RequestParam Long requestId) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Complete request
        req.setStatus(RequestStatus.COMPLETED);
        req.setCompletionTime(LocalDateTime.now());
        requestRepository.save(req);

        // Make payment
        Payment payment = new Payment();
        payment.setRequest(req);
        payment.setAmount(req.getService().getBasePrice());
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setPaymentTime(LocalDateTime.now());
        payment.setTransactionId("TXN-" + System.currentTimeMillis());

        Payment savedPayment = paymentRepository.save(payment);

        // Send payment emails
        mailService.sendEmail(req.getCustomer().getEmail(),
                "Payment Successful",
                "Payment of Rs." + payment.getAmount() +
                        " completed successfully. Transaction ID: " + payment.getTransactionId());

        mailService.sendEmail(req.getProvider().getEmail(),
                "Payment Received",
                "Customer has paid Rs." + payment.getAmount() +
                        " for service " + req.getService().getServiceType() +
                        ". Transaction ID: " + payment.getTransactionId());

        return savedPayment;
    }

    // 🔹 Get all requests
    @GetMapping("/all")
    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }
}
