package com.example.demo.dto;

public class AssesmentResponse {
	
	private String status;
	
	private String certificateUrl;

	public AssesmentResponse(String status, String certificateUrl) {
		
		this.status = status;
		this.certificateUrl = certificateUrl;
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
