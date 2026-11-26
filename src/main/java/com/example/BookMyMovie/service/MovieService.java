package com.example.BookMyMovie.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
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

    /// add movie
    public void addMovie(String movieName, MultipartFile poster,  String language , LocalDateTime time ) throws IOException {

        Movie movie = new Movie();
        movie.setName(movieName);
       
        movie.setLanguage(language);
        movie.setMovieDataTime( time);
        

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
        //TODO:access key me gadbad h
        String posterThumbnailUrl = s3StorageService.uploadFile(compressedThumbnailFile, uniquePosterFileName);

        // store in db
        movie.setPosterThumbnailUrl(  posterThumbnailUrl);

        movieRepository.save(movie);

    }

    //
    
     /// update movie
    public void updateMovie( Long id ,String newMovieName, MultipartFile newPoster,  String newLanguage , LocalDateTime newTime ) throws IOException {

        Movie movie =  movieRepository.findById( id).orElseThrow( () ->  new RuntimeException("movied does not exist "));

        movie.setName( newMovieName);
       
        movie.setLanguage(newLanguage);
        movie.setMovieDataTime( newTime);
        

        //poster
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
        //TODO:access key me gadbad h
        String posterThumbnailUrl = s3StorageService.uploadFile(compressedThumbnailFile, uniquePosterFileName);

       
        movie.setPosterThumbnailUrl(  posterThumbnailUrl);


  // store in db
        movieRepository.save(movie);

    }


//delete movie
    public String  deleteMovie(Long movieId){
        Boolean isExist = movieRepository.existsById(movieId);
        if(isExist){
        movieRepository.deleteById(movieId);


        return "movie deleted successfully";

        }

        return "movie does not exist";

    }
 

    //displey movie
    public DisplayMovieResponseDTO displayMovieInfo() {

        DisplayMovieResponseDTO response = new DisplayMovieResponseDTO();

        List<Movie> movieList = movieRepository.findAll();

        for (Movie movie : movieList) {
            response.setId(movie.getId());
            response.setName(movie.getName());
            response.setPosterThumbnailUrl(movie.getPosterThumbnailUrl());
            response.setName(movie.getName());
            response.setMovieDateTime(movie.getMovieDataTime());
        }

        return response;
    }

}
