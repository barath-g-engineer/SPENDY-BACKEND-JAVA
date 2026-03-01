package com.barath.spendy.service;

import com.barath.spendy.dto.UserResponseDTO;
import java.util.List;

public interface UserService {
    UserResponseDTO createUser(String username, String email, String password);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Integer id);
    void deleteUser(Integer id);
}
