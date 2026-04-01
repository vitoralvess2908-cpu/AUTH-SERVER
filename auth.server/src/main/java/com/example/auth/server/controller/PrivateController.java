package com.example.auth.server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("private")
public class PrivateController {

    @GetMapping
    public String getMessage(){
        return "Private message";
    }

}
