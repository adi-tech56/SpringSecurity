package com.example.SpringSecure.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpRequest;

@RestController
public class HomeController {
    @GetMapping("hello")
    public String greet(HttpServletRequest rq){

//        return "Hello World"+ rq.getSession().getId();
        return "Hello World";
    }
}
