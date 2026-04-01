package com.example.auth.server.controller;

import com.example.auth.server.model.User;
import com.example.auth.server.service.EmailAlreadyExistsException;
import com.example.auth.server.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("cadastro")
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping
    String cadastroUser(@RequestBody User user) throws EmailAlreadyExistsException {
        userService.cadastro(user);
        return "Usuário cadastrado com sucesso";
    }

}
