package com.example.movies.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.movies.model.Movies;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface MovieRepository extends MongoRepository<Movies, String>{
        Page<Movies> findAll(Pageable pageable);

}
