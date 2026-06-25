package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;

@Service
public class AddCandidateService {
	
	@Autowired
	private CandidateRepository candidateRepository;
	
	public  String AddCandidate(Candidate candidate) {
		candidateRepository.save(candidate);
		
		return "Candidate added successfully";
	}

}
