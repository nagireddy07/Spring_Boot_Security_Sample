package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {
	@GetMapping("/")
	public String greet(HttpServletRequest req) {
		return "Secured Data ";
	}
	
	@GetMapping("about")
	public String about(HttpServletRequest req) {
		return "About me  "+req.getSession().getId();
	}
	
	
}
