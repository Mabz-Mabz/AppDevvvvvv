package com.pup.taguig.Service;

import com.pup.taguig.DTO.*;

public interface BlogService {
	public PageResponseDTO<BlogListResponseDTO> retrieveBlogs(String q, Long authorId, Long categoryId, Long tagId, int page);

    public BlogDetailResponseDTO retrieveBlogById(Long id);

    public BlogDetailResponseDTO addBlog(BlogRequestDTO request);

    public BlogDetailResponseDTO updateBlog(Long id, BlogRequestDTO request);

    public void deleteBlog(Long id);
}
