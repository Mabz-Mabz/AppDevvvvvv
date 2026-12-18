package com.pup.taguig.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {
	@NotBlank(message = "Name is required")
	@Size(max = 255, message = "Name must be 255 characters or less")
	private String name;
	@NotBlank(message = "Email is required")
	@Email(message = "Email is not valid")
	@Size(max = 255, message = "Email must be 255 characters or less")
	private String email;
	private Long statusId;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getStatusId() {
		return statusId;
	}
	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}
	public UserRequestDTO() {
		super();
	}

}
