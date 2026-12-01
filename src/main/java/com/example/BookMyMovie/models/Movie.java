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

    public Movie(Long id, String language, LocalDateTime movieDataTime, String name, String posterThumbnailUrl) {
        this.id = id;
        this.language = language;
        this.movieDataTime = movieDataTime;
        this.name = name;
        this.posterThumbnailUrl = posterThumbnailUrl;
    }

    public Movie() {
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

}
