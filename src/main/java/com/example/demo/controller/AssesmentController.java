package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AssesmentRequest;
import com.example.demo.dto.AssesmentResponse;
import com.example.demo.service.AssesmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assessment")
public class AssesmentController {
	
	@Autowired
	private 	AssesmentService service;
	
	@PostMapping("/submit")
	public AssesmentResponse submit(@Valid @RequestBody AssesmentRequest request) {
		
		return service.submit(request);
	}

}
