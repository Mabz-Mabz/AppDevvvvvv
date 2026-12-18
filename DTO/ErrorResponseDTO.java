package com.pup.taguig.DTO;

import java.util.Map;

public class ErrorResponseDTO {
	private int status;
	private String message;
	private Map<String, String> errors;
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Map<String, String> getErrors() {
		return errors;
	}
	public void setErrors(Map<String, String> errors) {
		this.errors = errors;
	}
	public ErrorResponseDTO() {
		super();
	}

}
