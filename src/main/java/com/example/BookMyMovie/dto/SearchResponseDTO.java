package com.example.BookMyMovie.dto;

import java.time.LocalDateTime;

public class SearchResponseDTO {
    private Long id;
    private String name;
    private String posterThumbnailUrl;
    private String language;
    private LocalDateTime movieDataTime;

    public SearchResponseDTO() {
    }

    public SearchResponseDTO(Long id, String name, String posterThumbnailUrl, String language,
            LocalDateTime movieDataTime) {
        this.id = id;
        this.name = name;
        this.posterThumbnailUrl = posterThumbnailUrl;
        this.language = language;
        this.movieDataTime = movieDataTime;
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
