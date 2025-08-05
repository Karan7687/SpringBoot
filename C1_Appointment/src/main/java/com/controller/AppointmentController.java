package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppointmentController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello, World!";
	}
}
