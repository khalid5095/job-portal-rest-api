package com.khalid.jobapp.controller;

import com.khalid.jobapp.model.User;
import com.khalid.jobapp.service.UserRegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserRegisterService userRegisterService;
    @PostMapping("register")
    public User register(@RequestBody User user){
        return userRegisterService.saveUser(user);
    }
}
