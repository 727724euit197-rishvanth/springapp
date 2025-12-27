package com.examly.springapp.service;

import com.examly.springapp.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User saveUser(User user);
    List<User> findAllUsers();
    Optional<User> findUserById(Long id);
    User updateUser(Long id, User userDetails);
    void deleteUser(Long id);
}
