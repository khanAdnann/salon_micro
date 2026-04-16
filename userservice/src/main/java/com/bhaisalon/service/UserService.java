package com.bhaisalon.service;

import java.util.List;
import java.util.Optional;

import com.bhaisalon.model.User;

public interface UserService {

    
    public User createUser(User user) throws Exception;

   Optional<User> getUserById(Long id) throws Exception;

    public User updateUser(Long id, User updatedUser) throws Exception;

    public void deleteUser(Long id) throws Exception;

    public List<User> getAllUsers() throws Exception;


}
