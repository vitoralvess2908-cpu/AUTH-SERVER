package com.example.auth.server.service;

import com.example.auth.server.model.User;
import com.example.auth.server.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User cadastro(User userRequest) throws EmailAlreadyExistsException {
        if(userRepository.findByUsername(userRequest.getUsername()) != null)
            throw new EmailAlreadyExistsException("E-mail já cadastrado");


        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        return userRepository.save(user);
    }
}
