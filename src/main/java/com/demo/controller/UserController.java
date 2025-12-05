package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.User;
import com.demo.service.JwtService;
import com.demo.service.UserService;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	
	@Autowired
	private JwtService jwtservice;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	
	
	@PostMapping("register")
	public User registerUser(@RequestBody User user) {
		
		return service.registerUser(user);
	}
	
	@GetMapping("user/{username}")
	public User getUser(@PathVariable("username") String username) {
		return service.getUser(username);
	}
	
	@PostMapping("login")
	public String loginUser(@RequestBody User user) {
		
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
		
		if(authentication.isAuthenticated())
			return "JwtToken : " + jwtservice.generateToken(user.getUsername());
		
		return "Failed";
	}
}
