package com.momos.momos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MomosApplication {

	public static void main(String[] args) {

		SpringApplication.run(MomosApplication.class, args);
	}

}
