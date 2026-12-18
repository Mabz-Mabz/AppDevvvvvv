package com.pup.taguig.Service;

import java.util.List;

import com.pup.taguig.DTO.*;

public interface TrashService {
	public List<TrashUserDTO> retrieveDeletedUsers();

    public List<TrashBlogDTO> retrieveDeletedBlogs();

    public UserResponseDTO restoreUser(Long id);

    public BlogDetailResponseDTO restoreBlog(Long id);

    public void deleteUserForever(Long id);

    public void deleteBlogForever(Long id);
}
