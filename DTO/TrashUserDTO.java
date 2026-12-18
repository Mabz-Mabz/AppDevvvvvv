package com.pup.taguig.DTO;

import java.time.LocalDateTime;

public class TrashUserDTO {
	private Long id;
	private String name;
	private LocalDateTime deletedAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}
	public void setDeletedAt(LocalDateTime deletedAt) {
		this.deletedAt = deletedAt;
	}
	public TrashUserDTO() {
		super();
	}

}
