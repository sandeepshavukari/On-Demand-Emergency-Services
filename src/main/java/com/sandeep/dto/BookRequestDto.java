package com.sandeep.dto;

import java.time.LocalDateTime;

public class BookRequestDto {
    private Long customerId;
    private Long providerId;
    private Long serviceId;
    private LocalDateTime scheduledTime; // customer-defined time

    // --- Getters & Setters ---
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public Long getProviderId() { return providerId; }
    public void setProviderId(Long providerId) { this.providerId = providerId; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }
}
