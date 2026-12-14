package com.example.BookMyMovie.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String posterThumbnailUrl;
    private String language;
    private LocalDateTime movieDataTime;
    private Double rating;

    public Movie() {
    }

    public Movie(Long id, String language, LocalDateTime movieDataTime, String name, String posterThumbnailUrl,
            Double rating) {
        this.id = id;
        this.language = language;
        this.movieDataTime = movieDataTime;
        this.name = name;
        this.posterThumbnailUrl = posterThumbnailUrl;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosterThumbnailUrl() {
        return posterThumbnailUrl;
    }

    public void setPosterThumbnailUrl(String posterThumbnailUrl) {
        this.posterThumbnailUrl = posterThumbnailUrl;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public LocalDateTime getMovieDataTime() {
        return movieDataTime;
    }

    public void setMovieDataTime(LocalDateTime movieDataTime) {
        this.movieDataTime = movieDataTime;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

}
