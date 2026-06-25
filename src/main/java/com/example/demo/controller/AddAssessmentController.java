package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Assesment;
import com.example.demo.service.AddAssesmentService;

@RestController
@RequestMapping("/api/assessments")
public class AddAssessmentController {

    @Autowired
    private AddAssesmentService assessmentService;

    
    //Add Assesment  details
    @PostMapping
    public String saveAssessment(
            @RequestBody Assesment assessment) {

        assessmentService.addAssesment(assessment);
        
        return "Assesment details added successfully";
                
    }
    
}