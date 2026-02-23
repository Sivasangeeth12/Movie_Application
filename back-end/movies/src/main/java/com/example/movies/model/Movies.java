package com.example.movies.model;


import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "movies")
public class Movies {
    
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
