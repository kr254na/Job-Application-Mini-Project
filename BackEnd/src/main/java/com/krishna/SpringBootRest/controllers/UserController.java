package com.krishna.SpringBootRest.controllers;

import com.krishna.SpringBootRest.model.User;
import com.krishna.SpringBootRest.service.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins="http://localhost:3000")
@RestController
public class UserController
{
    @Autowired
    private MyUserDetailsService service;
    @PostMapping("/register")
    public User saveUser(@RequestBody User user)
    {
        return service.saveUser(user);
    }
}
