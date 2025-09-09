package com.sandeep.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "services")
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String serviceType;
    private Double basePrice;

    public ServiceEntity(Long serviceId, String serviceType, Double basePrice) {
        this.serviceId = serviceId;
        this.serviceType = serviceType;
        this.basePrice = basePrice;
    }

    public ServiceEntity() {
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }
}
