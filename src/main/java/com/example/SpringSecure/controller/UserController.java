package com.example.SpringSecure.controller;

import com.example.SpringSecure.model.Users;
import com.example.SpringSecure.service.JwtService;
import com.example.SpringSecure.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.*;

@RestController
public class UserController {
    @Autowired
    private UserService service;

    @Autowired
    private JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;
    @PostMapping("register")
    public Users register(@RequestBody Users user) {
        return service.saveUser(user);

    }
    @GetMapping("/client-ip")
    public String Identity() {
//      return service.Ip();
        return service.Mac();
    }
    @PostMapping("login")
    public String login(@RequestBody Users user) {
        Authentication authentication =authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

if(authentication.isAuthenticated())
//    return jwtService.generateToken(user.getUsername(),service.Ip());
    return jwtService.generateToken(user.getUsername(),service.Mac());
else
    return "Failed Login";

    }


}
