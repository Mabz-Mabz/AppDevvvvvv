package com.pup.taguig.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.DTO.CommentRequestDTO;
import com.pup.taguig.DTO.CommentResponseDTO;
import com.pup.taguig.Exceptions.BadRequestException;
import com.pup.taguig.Exceptions.NotFoundException;
import com.pup.taguig.Model.Comment;
import com.pup.taguig.Repository.BlogMapper;
import com.pup.taguig.Repository.CommentMapper;
import com.pup.taguig.Repository.UserMapper;

@Service
public class CommentServiceImpl implements CommentService {
	@Autowired
    CommentMapper commentMapper;

    @Autowired
    BlogMapper blogMapper;

    @Autowired
    UserMapper userMapper;

    @Override
    public List<CommentResponseDTO> retrieveComments(Long blogId) {

        if(blogMapper.findById(blogId) == null) {
            throw new NotFoundException("Blog not found");
        }

        List<Comment> comments = commentMapper.findByBlogId(blogId);
        List<CommentResponseDTO> dto = new ArrayList<CommentResponseDTO>();

        for(Comment comment : comments) {
            dto.add(toResponse(comment));
        }

        return dto;
    }

    @Override
    public CommentResponseDTO addComment(Long blogId, CommentRequestDTO request) {

        if(blogMapper.findById(blogId) == null) {
            throw new NotFoundException("Blog not found");
        }

        if(userMapper.findById(request.getUserId()) == null) {
            throw new BadRequestException("userId", "User not found");
        }

        Comment comment = new Comment();

        comment.setBlogId(blogId);
        comment.setUserId(request.getUserId());
        comment.setBody(request.getBody().trim());

        commentMapper.insert(comment);

        return toResponse(commentMapper.findById(comment.getId()));
    }

    @Override
    public void deleteComment(Long id) {

        if(commentMapper.findById(id) == null) {
            throw new NotFoundException("Comment not found");
        }

        // comments are deleted permanently
        commentMapper.delete(id);
    }

    private CommentResponseDTO toResponse(Comment comment) {

        CommentResponseDTO response = new CommentResponseDTO();

        response.setId(comment.getId());
        response.setBlogId(comment.getBlogId());
        response.setUserId(comment.getUserId());
        response.setUserName(comment.getUserName());
        response.setBody(comment.getBody());
        response.setCreatedAt(comment.getCreatedAt());

        return response;
    }

}
