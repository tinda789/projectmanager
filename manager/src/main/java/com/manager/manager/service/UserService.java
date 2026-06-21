package com.manager.manager.service;

import com.manager.manager.dto.UserDTO;
import com.manager.manager.model.User;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User createUser(UserDTO dto);
    void deleteUser(String id);
    User updateUser(String id, UserDTO dto);
}