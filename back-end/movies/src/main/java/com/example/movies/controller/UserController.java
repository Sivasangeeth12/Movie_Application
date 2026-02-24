package com.example.movies.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.movies.model.Users;
import com.example.movies.service.UserService;

@CrossOrigin("http://localhost:5173")
@RestController
public class UserController {
    
    @Autowired
    private UserService userService;

    @GetMapping("/userDetails")
    public List<Users> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/userDetails/{id}")
    public Users getUserById(@PathVariable String id){
        return userService.getUserById(id);
    }

}
