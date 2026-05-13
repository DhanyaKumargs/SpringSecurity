package com.example.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class controller {
	
	@GetMapping("/")
	public String getName(HttpServletRequest req) {
		return "Dhanya Kumar "+ req.getSession().getId();
	}
	
	

}
