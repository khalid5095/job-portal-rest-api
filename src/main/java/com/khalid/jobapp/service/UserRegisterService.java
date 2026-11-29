package com.khalid.jobapp.service;

import com.khalid.jobapp.model.User;
import com.khalid.jobapp.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegisterService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public UserRegisterService(UserRepository repo,
                               BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public User saveUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}