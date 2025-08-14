package com.example.SpringSecure.service;

import com.example.SpringSecure.Repo.UserRepo;
import com.example.SpringSecure.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users saveUser(Users user) {
        //Bcrypt encodded
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

}
