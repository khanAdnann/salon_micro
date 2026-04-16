package com.catagory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CatogoryserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CatogoryserviceApplication.class, args);
	}

}
