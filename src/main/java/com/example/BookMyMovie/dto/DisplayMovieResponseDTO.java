package com.example.BookMyMovie.dto;

import java.time.LocalDateTime;

public class DisplayMovieResponseDTO {

    private Long id;
    private String name;
    private String posterThumbnailUrl;
    private String language;
    private LocalDateTime movieDateTime;

    public DisplayMovieResponseDTO(Long id, String language, LocalDateTime movieDateTime, String name,
            String posterThumbnailUrl) {
        this.id = id;
        this.language = language;
        this.movieDateTime = movieDateTime;
        this.name = name;
        this.posterThumbnailUrl = posterThumbnailUrl;
    }

    public DisplayMovieResponseDTO() {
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

    public LocalDateTime getMovieDateTime() {
        return movieDateTime;
    }

    public void setMovieDateTime(LocalDateTime movieDateTime) {
        this.movieDateTime = movieDateTime;
    }

}
