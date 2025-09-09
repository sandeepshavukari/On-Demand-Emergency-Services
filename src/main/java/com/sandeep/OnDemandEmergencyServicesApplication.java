package com.sandeep;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication

@EntityScan("com.sandeep.entity")
@EnableJpaRepositories("com.sandeep.repository")
public class OnDemandEmergencyServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnDemandEmergencyServicesApplication.class, args);
	}

}
