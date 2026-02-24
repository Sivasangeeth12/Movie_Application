package com.example.movies.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movies.model.Users;
import java.util.Collections;
import java.util.List;

import com.example.movies.repository.UsersRepository;

@Service
public class UserService {
    
    @Autowired
    private UsersRepository usersRepository;

    public List<Users> getAllUsers(){
        return usersRepository.findAll();
    }

    public Users getUserById(String id){
        return usersRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
    }
}
