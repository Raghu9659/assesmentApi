package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Candidate;
import com.example.demo.service.AddCandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private AddCandidateService candidateService;

    @PostMapping
    public String saveCandidate(
            @RequestBody Candidate candidate) {

         candidateService.AddCandidate(candidate);
         
         return "Candidate added successfully";
    }
    
}
