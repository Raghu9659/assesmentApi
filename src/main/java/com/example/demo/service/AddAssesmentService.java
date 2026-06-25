package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Assesment;
import com.example.demo.repository.AssesmentRepository;

@Service
public class AddAssesmentService {
	
	@Autowired
	private AssesmentRepository assesmentRepository;
	
	public String addAssesment(Assesment assessment) {
		
		 assesmentRepository.save(assessment);
		 
		 return "Assesment details added successfully";
	}

}
