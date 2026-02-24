package com.example.movies.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.movies.model.Users;

public interface UsersRepository extends MongoRepository<Users, String> {
    
}
