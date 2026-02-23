package com.example.movies.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.movies.model.Movies;
import com.example.movies.repository.MovieRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

@Service
public class MovieService 
{
    
    @Autowired
    private MovieRepository movieRepository;

    public List<Movies> getAllMovies(){
        return movieRepository.findAll();
    }
    public List<Movies> getLimitedMovies() {
        Pageable limit = PageRequest.of(0, 100);
    return movieRepository.findAll(limit).getContent();
}

    public Movies getMoviesById(String id){
        
        return movieRepository.findById(id).orElseThrow(()->new RuntimeException("Movie not found. Enter valid ID"));
    }

    public String deleteMovieById(String id){
        if(id != null && movieRepository.findById(id) != null){
            // return "Movie not found";
            movieRepository.deleteById(id);
            return "Movie deleted successfully. Id : " +id;
        }
        return "Movie not found";
    }

    public Movies createMovies(Movies movie){
        return movieRepository.save(movie);
    }


    public String updateMoviesById(Movies movie, String id)
    {
        Movies oldMovie = movieRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
        if (movie.getPlot() != null) oldMovie.setPlot(movie.getPlot());
        if (movie.getGenres() != null) oldMovie.setGenres(movie.getGenres());
        if (movie.getRuntime() != 0) oldMovie.setRuntime(movie.getRuntime());
        if (movie.getCast() != null) oldMovie.setCast(movie.getCast());
        if (movie.getPoster() != null) oldMovie.setPoster(movie.getPoster());
        if (movie.getTitle() != null) oldMovie.setTitle(movie.getTitle());
        if (movie.getFullplot() != null) oldMovie.setFullplot(movie.getFullplot());
        if (movie.getLanguages() != null) oldMovie.setLanguages(movie.getLanguages());
        if (movie.getReleased() != null) oldMovie.setReleased(movie.getReleased());
        if (movie.getDirectors() != null) oldMovie.setDirectors(movie.getDirectors());
        if (movie.getRated() != null) oldMovie.setRated(movie.getRated());
        if (movie.getAwards() != null) oldMovie.setAwards(movie.getAwards());
        if (movie.getImdb() != null) oldMovie.setImdb(movie.getImdb());
        if (movie.getType() != null) oldMovie.setType(movie.getType());

        movieRepository.save(oldMovie);
        return "Movie updated successfully. Id : " + id;
    }
}

