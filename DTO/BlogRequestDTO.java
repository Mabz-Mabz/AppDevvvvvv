package com.pup.taguig.DTO;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BlogRequestDTO {
	@NotNull(message = "Author is required")
	private Long userId;
	private Long categoryId;
	@NotBlank(message = "Title is required")
	@Size(max = 255, message = "Title must be 255 characters or less")
	private String title;
	@Size(max = 255, message = "Description must be 255 characters or less")
	private String description;
	@NotBlank(message = "Body is required")
	private String body;
	private List<Long> tagIds;
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public List<Long> getTagIds() {
		return tagIds;
	}
	public void setTagIds(List<Long> tagIds) {
		this.tagIds = tagIds;
	}
	public BlogRequestDTO() {
		super();
	}

}
