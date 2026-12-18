package com.pup.taguig.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pup.taguig.Model.*;

@Mapper
public interface UserMapper {
    int insert(User user);

    List<User> findAll(@Param("q") String q,
                       @Param("statusId") Long statusId,
                       @Param("size") int size,
                       @Param("offset") int offset);

    int countAll(@Param("q") String q,
                 @Param("statusId") Long statusId);

    List<User> findOptions();

    // active users only
    User findById(Long id);

    // looks at all users, even the ones in Trash (the email is unique for everybody)
    User findByEmail(String email);

    int update(User user);

    int softDelete(Long id);

    // Trash
    List<User> findDeleted();

    User findDeletedById(Long id);

    int restore(Long id);

    int delete(Long id);
}
