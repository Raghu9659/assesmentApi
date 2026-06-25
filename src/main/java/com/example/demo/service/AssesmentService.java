package com.example.demo.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AssesmentRequest;
import com.example.demo.dto.AssesmentResponse;
import com.example.demo.entity.AssesmentResult;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AssesmentRepository;
import com.example.demo.repository.AssesmentResultRepository;
import com.example.demo.repository.CandidateRepository;

@Service // it tells this class contains business logic.
public class AssesmentService {
	
	
	@Autowired
	private CandidateRepository candidateRepository;
	
	@Autowired
	private  AssesmentRepository assesmentRepository;
	
	@Autowired
	private AssesmentResultRepository resultRepository;
	
	public AssesmentResponse submit(AssesmentRequest request) {
		
		if (!candidateRepository.existsById(request.getCandidateId())) {
			throw new ResourceNotFoundException("Candidate not found");
		}
		
		if (!assesmentRepository.existsById(request.getAssessmentId())) {
			throw new ResourceNotFoundException("Assesment not found");
		}
		
		String status = request.getScore() >= 50 ? "PASS" : "FAIL";
		
		String certificateUrl = "http://certificate.com/" + UUID.randomUUID();
		
		AssesmentResult result = new AssesmentResult();
		
		result.setCandidateId(request.getCandidateId());
		
		result.setAssessmentId(request.getAssessmentId());
		
		result.setTotalScore(request.getScore());
		
		result.setStatus(status);
		
		result.setCertificateUrl(certificateUrl);
		
		resultRepository.save(result);
		
		return new AssesmentResponse(status, certificateUrl);
	}

}
