package com.sandeep.controller;

import com.sandeep.entity.ServiceEntity;
import com.sandeep.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepository;

    @PostMapping("/add")
    public ServiceEntity addService(@RequestBody ServiceEntity service) {
        System.out.println("Incoming: " + service);
        return serviceRepository.save(service);
    }


    @GetMapping("/all")
    public List<ServiceEntity> getAllServices() {
        return serviceRepository.findAll();
    }
}
