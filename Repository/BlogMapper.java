package com.pup.taguig.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pup.taguig.Model.*;

@Mapper
public interface BlogMapper {
    int insert(Blog blog);

    List<Blog> findAll(@Param("q") String q,
                       @Param("authorId") Long authorId,
                       @Param("categoryId") Long categoryId,
                       @Param("tagId") Long tagId,
                       @Param("size") int size,
                       @Param("offset") int offset);

    int countAll(@Param("q") String q,
                 @Param("authorId") Long authorId,
                 @Param("categoryId") Long categoryId,
                 @Param("tagId") Long tagId);

    // active blogs only
    Blog findById(Long id);

    int update(Blog blog);

    int softDelete(Long id);

    // blog_tag table
    int insertBlogTag(@Param("blogId") Long blogId,
                      @Param("tagId") Long tagId);

    int deleteBlogTags(Long blogId);

    // Trash
    List<Blog> findDeleted();

    Blog findDeletedById(Long id);

    int restore(Long id);

    int delete(Long id);

    // used when a user is deleted forever
    int deleteBlogTagsByUserId(Long userId);

    int deleteByUserId(Long userId);
}
