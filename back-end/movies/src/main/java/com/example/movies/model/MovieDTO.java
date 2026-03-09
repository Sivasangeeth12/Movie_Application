package com.example.movies.model;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;

import lombok.Data;

@Data
public class MovieDTO {
    
    @Id
    private String id;
    private String plot;
    private List<String> genres;
    private int runtime;
    private List<String> cast;
    private String poster;
    private String title;
    private String fullplot;
    private List<String> languages;
    private Instant released;
    private List<String> directors;
    private List<String> writers;
    private String rated;
    private Map<String, String> awards;
    private Map<String, Number> imdb;
    private String type;
}
