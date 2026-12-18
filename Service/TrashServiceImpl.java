package com.pup.taguig.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pup.taguig.DTO.BlogDetailResponseDTO;
import com.pup.taguig.DTO.TrashBlogDTO;
import com.pup.taguig.DTO.TrashUserDTO;
import com.pup.taguig.DTO.UserResponseDTO;
import com.pup.taguig.Exceptions.NotFoundException;
import com.pup.taguig.Model.Blog;
import com.pup.taguig.Model.User;
import com.pup.taguig.Repository.BlogMapper;
import com.pup.taguig.Repository.CommentMapper;
import com.pup.taguig.Repository.UserMapper;

@Service
public class TrashServiceImpl implements TrashService {
	@Autowired
    UserMapper userMapper;

    @Autowired
    BlogMapper blogMapper;

    @Autowired
    CommentMapper commentMapper;

    @Autowired
    UserService userService;

    @Autowired
    BlogService blogService;

    @Override
    public List<TrashUserDTO> retrieveDeletedUsers() {

        List<User> users = userMapper.findDeleted();
        List<TrashUserDTO> dto = new ArrayList<TrashUserDTO>();

        for(User user : users) {

            TrashUserDTO response = new TrashUserDTO();

            response.setId(user.getId());
            response.setName(user.getName());
            response.setDeletedAt(user.getDeletedAt());

            dto.add(response);
        }

        return dto;
    }

    @Override
    public List<TrashBlogDTO> retrieveDeletedBlogs() {

        List<Blog> blogs = blogMapper.findDeleted();
        List<TrashBlogDTO> dto = new ArrayList<TrashBlogDTO>();

        for(Blog blog : blogs) {

            TrashBlogDTO response = new TrashBlogDTO();

            response.setId(blog.getId());
            response.setTitle(blog.getTitle());
            response.setAuthorName(blog.getAuthorName());
            response.setDeletedAt(blog.getDeletedAt());

            dto.add(response);
        }

        return dto;
    }

    @Override
    public UserResponseDTO restoreUser(Long id) {

        if(userMapper.findDeletedById(id) == null) {
            throw new NotFoundException("User not found in Trash");
        }

        userMapper.restore(id);

        return userService.retrieveUserById(id);
    }

    @Override
    public BlogDetailResponseDTO restoreBlog(Long id) {

        if(blogMapper.findDeletedById(id) == null) {
            throw new NotFoundException("Blog not found in Trash");
        }

        blogMapper.restore(id);

        return blogService.retrieveBlogById(id);
    }

    @Override
    @Transactional
    public void deleteUserForever(Long id) {

        if(userMapper.findDeletedById(id) == null) {
            throw new NotFoundException("User not found in Trash");
        }

        // the order matters because of the foreign keys
        commentMapper.deleteByBlogUserId(id);   // comments on the blogs of this user
        commentMapper.deleteByUserId(id);       // comments written by this user
        blogMapper.deleteBlogTagsByUserId(id);  // tag links of the blogs
        blogMapper.deleteByUserId(id);          // the blogs
        userMapper.delete(id);                  // the user
    }

    @Override
    @Transactional
    public void deleteBlogForever(Long id) {

        if(blogMapper.findDeletedById(id) == null) {
            throw new NotFoundException("Blog not found in Trash");
        }

        commentMapper.deleteByBlogId(id);
        blogMapper.deleteBlogTags(id);
        blogMapper.delete(id);
    }

}
