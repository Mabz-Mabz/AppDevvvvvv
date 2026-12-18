package com.pup.taguig.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.pup.taguig.Model.*;

@Mapper
public interface TagMapper {
    List<Tag> findAll();

    Tag findById(Long id);

    List<Tag> findByBlogId(Long blogId);
}
