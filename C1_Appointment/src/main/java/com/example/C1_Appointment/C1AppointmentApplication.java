package com.example.C1_Appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.C1_Appointment", "com.controller"})
public class C1AppointmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(C1AppointmentApplication.class, args);
	}

}
