package com.pup.taguig.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.DTO.OptionDTO;
import com.pup.taguig.DTO.PageResponseDTO;
import com.pup.taguig.DTO.UserRequestDTO;
import com.pup.taguig.DTO.UserResponseDTO;
import com.pup.taguig.Exceptions.BadRequestException;
import com.pup.taguig.Exceptions.ConflictException;
import com.pup.taguig.Exceptions.NotFoundException;
import com.pup.taguig.Model.User;
import com.pup.taguig.Repository.StatusMapper;
import com.pup.taguig.Repository.UserMapper;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
    UserMapper userMapper;

    @Autowired
    StatusMapper statusMapper;

    private static final int PAGE_SIZE = 10;

    @Override
    public PageResponseDTO<UserResponseDTO> retrieveUsers(String q, Long statusId, int page) {

        if(page < 1) {
            page = 1;
        }

        if(q != null) {
            q = q.trim();
        }

        int offset = (page - 1) * PAGE_SIZE;

        List<User> users = userMapper.findAll(q, statusId, PAGE_SIZE, offset);
        int totalItems = userMapper.countAll(q, statusId);
        int totalPages = (totalItems + PAGE_SIZE - 1) / PAGE_SIZE;

        List<UserResponseDTO> items = new ArrayList<UserResponseDTO>();

        for(User user : users) {
            items.add(toResponse(user));
        }

        PageResponseDTO<UserResponseDTO> response = new PageResponseDTO<UserResponseDTO>();

        response.setItems(items);
        response.setPage(page);
        response.setTotalPages(totalPages);
        response.setTotalItems(totalItems);

        return response;
    }

    @Override
    public List<OptionDTO> retrieveUserOptions() {

        List<User> users = userMapper.findOptions();
        List<OptionDTO> dto = new ArrayList<OptionDTO>();

        for(User user : users) {

            OptionDTO response = new OptionDTO();

            response.setId(user.getId());
            response.setName(user.getName());

            dto.add(response);
        }

        return dto;
    }

    @Override
    public UserResponseDTO retrieveUserById(Long id) {

        User user = userMapper.findById(id);

        if(user == null) {
            throw new NotFoundException("User not found");
        }

        return toResponse(user);
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO request) {

        String email = request.getEmail().trim();

        User sameEmail = userMapper.findByEmail(email);

        if(sameEmail != null) {
            throw new ConflictException("email", "Email already exists");
        }

        checkStatus(request.getStatusId());

        User user = new User();

        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setStatusId(request.getStatusId());

        userMapper.insert(user);

        return retrieveUserById(user.getId());
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO request) {

        User existing = userMapper.findById(id);

        if(existing == null) {
            throw new NotFoundException("User not found");
        }

        String email = request.getEmail().trim();

        // the user's own email is not a duplicate
        User sameEmail = userMapper.findByEmail(email);

        if(sameEmail != null && !sameEmail.getId().equals(id)) {
            throw new ConflictException("email", "Email already exists");
        }

        checkStatus(request.getStatusId());

        User user = new User();

        user.setId(id);
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setStatusId(request.getStatusId());

        userMapper.update(user);

        return retrieveUserById(id);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userMapper.findById(id);

        if(user == null) {
            throw new NotFoundException("User not found");
        }

        userMapper.softDelete(id);
    }

    // status is optional, but if it is sent it must exist
    private void checkStatus(Long statusId) {

        if(statusId != null && statusMapper.findById(statusId) == null) {
            throw new BadRequestException("statusId", "Status not found");
        }
    }

    private UserResponseDTO toResponse(User user) {

        UserResponseDTO response = new UserResponseDTO();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setStatusId(user.getStatusId());
        response.setStatusName(user.getStatusName());
        response.setBlogCount(user.getBlogCount());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }

}
