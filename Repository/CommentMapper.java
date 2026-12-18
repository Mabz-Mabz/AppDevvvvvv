package com.pup.taguig.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.pup.taguig.Model.*;

@Mapper
public interface CommentMapper {
    int insert(Comment comment);

    List<Comment> findByBlogId(Long blogId);

    Comment findById(Long id);

    int delete(Long id);

    // used when a blog is deleted forever
    int deleteByBlogId(Long blogId);

    // used when a user is deleted forever
    int deleteByUserId(Long userId);

    int deleteByBlogUserId(Long userId);
}
