package com.example.movies.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.movies.model.Movies;
import com.example.movies.repository.MovieRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import com.example.movies.model.MovieDTO;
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

    public Movies createMovies(MovieDTO movieDto){
        Movies m = new Movies();
        if (movieDto.getPlot() != null) m.setPlot(movieDto.getPlot());
        if (movieDto.getGenres() != null) m.setGenres(movieDto.getGenres());
        if (movieDto.getRuntime() != 0) m.setRuntime(movieDto.getRuntime());
        if (movieDto.getCast() != null) m.setCast(movieDto.getCast());
        if (movieDto.getPoster() != null) m.setPoster(movieDto.getPoster());
        if (movieDto.getTitle() != null) m.setTitle(movieDto.getTitle());
        if (movieDto.getFullplot() != null) m.setFullplot(movieDto.getFullplot());
        if (movieDto.getLanguages() != null) m.setLanguages(movieDto.getLanguages());
        if (movieDto.getReleased() != null) m.setReleased(movieDto.getReleased());
        if (movieDto.getDirectors() != null) m.setDirectors(movieDto.getDirectors());
        if (movieDto.getRated() != null) m.setRated(movieDto.getRated());
        if (movieDto.getAwards() != null) m.setAwards(movieDto.getAwards());
        if (movieDto.getImdb() != null) m.setImdb(movieDto.getImdb());
        if (movieDto.getType() != null) m.setType(movieDto.getType());
        return movieRepository.save(m);
    }


    public String updateMoviesById(MovieDTO movieDto, String id)
    {
        Movies oldMovie = movieRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
        if (movieDto.getPlot() != null) oldMovie.setPlot(movieDto.getPlot());
        if (movieDto.getGenres() != null) oldMovie.setGenres(movieDto.getGenres());
        if (movieDto.getRuntime() != 0) oldMovie.setRuntime(movieDto.getRuntime());
        if (movieDto.getCast() != null) oldMovie.setCast(movieDto.getCast());
        if (movieDto.getPoster() != null) oldMovie.setPoster(movieDto.getPoster());
        if (movieDto.getTitle() != null) oldMovie.setTitle(movieDto.getTitle());
        if (movieDto.getFullplot() != null) oldMovie.setFullplot(movieDto.getFullplot());
        if (movieDto.getLanguages() != null) oldMovie.setLanguages(movieDto.getLanguages());
        if (movieDto.getReleased() != null) oldMovie.setReleased(movieDto.getReleased());
        if (movieDto.getDirectors() != null) oldMovie.setDirectors(movieDto.getDirectors());
        if (movieDto.getRated() != null) oldMovie.setRated(movieDto.getRated());
        if (movieDto.getAwards() != null) oldMovie.setAwards(movieDto.getAwards());
        if (movieDto.getImdb() != null) oldMovie.setImdb(movieDto.getImdb());
        if (movieDto.getType() != null) oldMovie.setType(movieDto.getType());

        movieRepository.save(oldMovie);
        return "Movie updated successfully. Id : " + id;
    }
}

