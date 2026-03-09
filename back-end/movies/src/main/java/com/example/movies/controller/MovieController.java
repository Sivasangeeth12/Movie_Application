package com.example.movies.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.movies.model.Movies;
import com.example.movies.service.MovieService;
import com.example.movies.model.MovieDTO;
@CrossOrigin("http://localhost:5173")
@RestController
public class MovieController {
    
    @Autowired
    private MovieService movieService;

    @GetMapping("/allMovies")
    public List<Movies> getAllMovies(){
        return movieService.getAllMovies();
    }

    @GetMapping("/moviesToDisplay")
    public List<Movies> getMovies() {
        return movieService.getLimitedMovies();
}

    @GetMapping("/movies/{id}")
    public Movies getMovieById(@PathVariable String id){
        return movieService.getMoviesById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovieById(@PathVariable String id){
        return movieService.deleteMovieById(id);
    }
    
    @PostMapping("/create")
    public Movies createMovie(@RequestBody MovieDTO moviedto){
        return movieService.createMovies(moviedto);
    }

    @PatchMapping("/update/{id}")
    public String updateMoviesById(@RequestBody MovieDTO movieDto, @PathVariable String id){
        return movieService.updateMoviesById(movieDto, id);
    }
}
