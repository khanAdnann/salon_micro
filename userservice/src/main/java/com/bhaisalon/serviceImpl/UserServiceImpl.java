package com.bhaisalon.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhaisalon.exception.UserException;
import com.bhaisalon.model.User;
import com.bhaisalon.repository.UserRepository;
import com.bhaisalon.service.UserService;


@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;


    @Override
    public User createUser(User user) throws Exception {
        // Implementation for creating a user
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) throws Exception {
        // Implementation for getting a user by ID
         Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            return userOptional;
        } else {
            throw new UserException("User not found with id: " + id);
        }
    }

    @Override
    public User updateUser(Long id, User updatedUser) throws Exception {
        // Implementation for updating a user
       Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();
            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setPhone(updatedUser.getPhone());
            existingUser.setRole(updatedUser.getRole());
            existingUser.setPassword(updatedUser.getPassword());
            return userRepository.save(existingUser);
        } else {
            throw new UserException("User not found with id: " + id);
        }
    }

    @Override
    public void deleteUser(Long id) throws Exception {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            userRepository.deleteById(id);
        } else {
            throw new UserException("User not found with id: " + id);
        }
    }

    @Override
    public List<User> getAllUsers() throws Exception {
        // Implementation for getting all users
         List<User> users = userRepository.findAll();
         return users;
    }

}
