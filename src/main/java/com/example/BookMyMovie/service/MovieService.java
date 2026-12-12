package com.example.BookMyMovie.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.BookMyMovie.dto.CustomMultipartFile;
import com.example.BookMyMovie.dto.DisplayMovieResponseDTO;
import com.example.BookMyMovie.models.Movie;
import com.example.BookMyMovie.repository.MovieRepository;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class MovieService {

    @Autowired
    public S3StorageService s3StorageService;

    @Autowired
    public MovieRepository movieRepository;

    @Autowired
    public SeatService seatService;

    /// add movie
    public void addMovie(String movieName, MultipartFile poster, String language, LocalDateTime time)
            throws IOException {

        Movie movie = new Movie();
        movie.setName(movieName);

        movie.setLanguage(language);
        movie.setMovieDataTime(time);

        // unique file name
        String uniquePosterFileName = UUID.randomUUID() + "-thumbnail-" + poster.getOriginalFilename();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            // compress image byte
            Thumbnails.of(poster.getInputStream())
                    .scale(1.0)
                    .outputQuality(0.75)
                    .toOutputStream(outputStream);
        } catch (Exception e) {

        }

        /// convert byte[] into multipart
        MultipartFile compressedThumbnailFile = new CustomMultipartFile(
                outputStream.toByteArray(),
                "file",
                poster.getOriginalFilename(),
                poster.getContentType());

        // minio store
        String posterThumbnailUrl = s3StorageService.uploadFile(compressedThumbnailFile, uniquePosterFileName);

        // store in db
        movie.setPosterThumbnailUrl(posterThumbnailUrl);

        movieRepository.save(movie);
        Long movieId = movie.getId();

        System.out.println("movie id : " + movieId);
        seatService.storeSeat(movieId);

        // return movieId;

    }

    /// update movie
    public void updateMovie(Long id, String newMovieName, MultipartFile newPoster, String newLanguage,
            LocalDateTime newTime) throws IOException {

        Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("movied does not exist "));

        movie.setName(newMovieName);
        movie.setLanguage(newLanguage);
        movie.setMovieDataTime(newTime);

        // poster
        // unique file name
        // delete old poster
        String oldPoster = movie.getPosterThumbnailUrl();
        s3StorageService.deleteMoviePoster(oldPoster);

        // add new
        String newUniquePosterFileName = UUID.randomUUID() + "-thumbnail-" + newPoster.getOriginalFilename();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            // compress image byte
            Thumbnails.of(newPoster.getInputStream())
                    .scale(1.0)
                    .outputQuality(0.75)
                    .toOutputStream(outputStream);
        } catch (Exception e) {

        }

        /// convert byte[] into multipart
        MultipartFile compressedThumbnailFile = new CustomMultipartFile(
                outputStream.toByteArray(),
                "file",
                newPoster.getOriginalFilename(),
                newPoster.getContentType());

        // minio store
        String posterThumbnailUrl = s3StorageService.uploadFile(compressedThumbnailFile, newUniquePosterFileName);

        movie.setPosterThumbnailUrl(posterThumbnailUrl);

        // store in db
        movieRepository.save(movie);

    }

    // delete movie
    public String deleteMovie(Long movieId) {
        Boolean isExist = movieRepository.existsById(movieId);
        if (isExist) {
            Movie movieInfo = movieRepository.findById(movieId)
                    .orElseThrow(() -> new RuntimeException("movie does not exist "));

            // delete from minio bucket
            String thumbnailFileName = movieInfo.getPosterThumbnailUrl()
                    .substring(movieInfo.getPosterThumbnailUrl().lastIndexOf("/") + 1);
            s3StorageService.deleteMoviePoster(thumbnailFileName);

            // delete from db
            movieRepository.deleteById(movieId);

            return "movie deleted successfully";

        }

        return "movie does not exist";

    }

    // All delete movie
    public String deleteAllMovie() {

        // delete from minio bucket
        List<Movie> listOfMovie = movieRepository.findAll();

        // delete from db and minio
        s3StorageService.deleteAllMoviePoster(listOfMovie);
        movieRepository.deleteAll();

        return "All movie deleted successfully";

    }

    // displey movie
    public DisplayMovieResponseDTO displayMovieInfo() {

        DisplayMovieResponseDTO response = new DisplayMovieResponseDTO();

        List<Movie> movieList = movieRepository.findAll();
        movieList.forEach(movie -> {
            response.setId(movie.getId());
            response.setName(movie.getName());
            response.setPosterThumbnailUrl(movie.getPosterThumbnailUrl());
            response.setLanguage(movie.getLanguage());
            response.setMovieDateTime(movie.getMovieDataTime());
        });

        return response;
    }

}
