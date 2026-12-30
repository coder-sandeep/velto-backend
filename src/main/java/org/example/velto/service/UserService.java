package org.example.velto.service;

import org.example.velto.entity.User;
import org.example.velto.repository.UserRespository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRespository userRepository;

    public UserService(UserRespository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }
}