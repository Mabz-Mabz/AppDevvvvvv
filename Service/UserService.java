package com.pup.taguig.Service;

import java.util.List;

import com.pup.taguig.DTO.*;

public interface UserService {
	public PageResponseDTO<UserResponseDTO> retrieveUsers(String q, Long statusId, int page);

    public List<OptionDTO> retrieveUserOptions();

    public UserResponseDTO retrieveUserById(Long id);

    public UserResponseDTO addUser(UserRequestDTO request);

    public UserResponseDTO updateUser(Long id, UserRequestDTO request);

    public void deleteUser(Long id);
}
