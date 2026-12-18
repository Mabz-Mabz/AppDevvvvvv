package com.pup.taguig.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.pup.taguig.Model.*;

@Mapper
public interface CategoryMapper {
    List<Category> findAll();

    Category findById(Long id);
}
