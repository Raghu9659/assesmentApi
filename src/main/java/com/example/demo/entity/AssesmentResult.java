package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Assesment_results")
public class AssesmentResult {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long candidateId;

	    private Long assessmentId;

	    private Integer totalScore;

	    private String status;

	    private String certificateUrl;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getCandidateId() {
			return candidateId;
		}

		public void setCandidateId(Long candidateId) {
			this.candidateId = candidateId;
		}

		public Long getAssessmentId() {
			return assessmentId;
		}

		public void setAssessmentId(Long assessmentId) {
			this.assessmentId = assessmentId;
		}

		public Integer getTotalScore() {
			return totalScore;
		}

		public void setTotalScore(Integer totalScore) {
			this.totalScore = totalScore;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getCertificateUrl() {
			return certificateUrl;
		}

		public void setCertificateUrl(String certificateUrl) {
			this.certificateUrl = certificateUrl;
		}
	    
	    

}
