package com.pup.taguig.Service;

import java.util.List;

import com.pup.taguig.DTO.*;

public interface CommentService {
	public List<CommentResponseDTO> retrieveComments(Long blogId);

    public CommentResponseDTO addComment(Long blogId, CommentRequestDTO request);

    public void deleteComment(Long id);
}
