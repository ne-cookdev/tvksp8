package rksp.task8.rooms_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RoomsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoomsServiceApplication.class, args);
	}

}
