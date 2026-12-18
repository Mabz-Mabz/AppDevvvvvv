package com.pup.taguig.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CommentRequestDTO {
	@NotNull(message = "Please choose who is commenting")
	private Long userId;
	@NotBlank(message = "Comment is required")
	@Size(max = 1000, message = "Comment must be 1000 characters or less")
	private String body;
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public CommentRequestDTO() {
		super();
	}

}
