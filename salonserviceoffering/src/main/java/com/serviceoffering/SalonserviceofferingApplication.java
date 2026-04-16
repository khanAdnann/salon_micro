package com.serviceoffering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SalonserviceofferingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalonserviceofferingApplication.class, args);
	}

}
