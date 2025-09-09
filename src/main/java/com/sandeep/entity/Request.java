//package com.sandeep.entity;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "requests")
//public class Request {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // Customer who books the service
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "customer_id", nullable = false)
//    private User customer;
//
//    // Service provider
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "provider_id", nullable = false)
//    private User provider;
//
//    // The service being booked
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "service_id", nullable = false)
//    private ServiceEntity service;
//
//    @Enumerated(EnumType.STRING)
//    private RequestStatus status;
//
//    private LocalDateTime requestTime;
//
//    private LocalDateTime completionTime;
//
//    private LocalDateTime scheduledTime;
//
//    public Request(LocalDateTime requestTime) {
//        this.requestTime = requestTime;
//    }
//
//    public LocalDateTime getScheduledTime() {
//        return scheduledTime;
//    }
//
//    public void setScheduledTime(LocalDateTime scheduledTime) {
//        this.scheduledTime = scheduledTime;
//    }
//
//    // --- Getters & Setters ---
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public User getCustomer() {
//        return customer;
//    }
//
//    public void setCustomer(User customer) {
//        this.customer = customer;
//    }
//
//    public User getProvider() {
//        return provider;
//    }
//
//    public void setProvider(User provider) {
//        this.provider = provider;
//    }
//
//    public ServiceEntity getService() {
//        return service;
//    }
//
//    public void setService(ServiceEntity service) {
//        this.service = service;
//    }
//
//    public RequestStatus getStatus() {
//        return status;
//    }
//
//    public void setStatus(RequestStatus status) {
//        this.status = status;
//    }
//
//    public LocalDateTime getRequestTime() {
//        return requestTime;
//    }
//
//    public void setRequestTime(LocalDateTime requestTime) {
//        this.requestTime = requestTime;
//    }
//
//    public LocalDateTime getCompletionTime() {
//        return completionTime;
//    }
//
//    public void setCompletionTime(LocalDateTime completionTime) {
//        this.completionTime = completionTime;
//    }
//}
package com.sandeep.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "requests")
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Customer who books the service
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    // Service provider
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id", nullable = false)
    private User provider;

    // The service being booked
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceEntity service;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    private LocalDateTime requestTime;
    private LocalDateTime completionTime;
    private LocalDateTime scheduledTime;

    // 🔹 Required by JPA
    public Request() {
    }

    // Optional convenience constructor
    public Request(LocalDateTime requestTime) {
        this.requestTime = requestTime;
    }

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public User getProvider() {
        return provider;
    }

    public void setProvider(User provider) {
        this.provider = provider;
    }

    public ServiceEntity getService() {
        return service;
    }

    public void setService(ServiceEntity service) {
        this.service = service;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(LocalDateTime requestTime) {
        this.requestTime = requestTime;
    }

    public LocalDateTime getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(LocalDateTime completionTime) {
        this.completionTime = completionTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
}
