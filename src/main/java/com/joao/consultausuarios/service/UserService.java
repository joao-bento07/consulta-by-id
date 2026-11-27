package com.joao.consultausuarios.service;

import com.joao.consultausuarios.exception.UserNotFoundException;
import com.joao.consultausuarios.model.User;
import com.joao.consultausuarios.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}