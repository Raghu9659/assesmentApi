package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public class AssesmentRequest {

    @NotNull(message = "candidate Id required")
    private Long candidateId;

    @NotNull(message = "Assessment Id required")
    private Long assessmentId;

    @NotNull(message = "score is required")
    private Integer score;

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

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}