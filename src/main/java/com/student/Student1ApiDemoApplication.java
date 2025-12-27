package com.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableDiscoveryClient
@SpringBootApplication
public class Student1ApiDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Student1ApiDemoApplication.class, args);
	}

}
