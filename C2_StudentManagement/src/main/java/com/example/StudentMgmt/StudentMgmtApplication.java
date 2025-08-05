package com.example.StudentMgmt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages={"com.example.C2_StudentManagement", "com.controller"})
public class StudentMgmtApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentMgmtApplication.class, args);
	}
}
