package com.example.BookMyMovie.controller;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.BookMyMovie.dto.DisplayMovieResponseDTO;
import com.example.BookMyMovie.service.MovieService;
import com.example.BookMyMovie.service.S3StorageService;

import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

@RestController
@RequestMapping("/api/movie")
  @CrossOrigin(origins = "*")

public class MovieController {
    //dependency injection

    private S3StorageService s3StorageService;
    private final MovieService movieService;
  
    MovieController(MovieService movieService , S3StorageService s3StorageService) {
        this.movieService = movieService;
        this.s3StorageService=s3StorageService;
    }

    
    // add movie
    @PostMapping ("/add")
    // @PostMapping ( value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addMovie(@RequestParam("movieName") String movieName,
            @ModelAttribute("poster") MultipartFile poster,
            @RequestParam("price") Long price,
            @RequestParam("language") String language , 
            @RequestParam("time")  LocalDateTime time
        ) throws IOException {

         movieService.addMovie(movieName, poster,language , time);
        return ResponseEntity.ok("Movie added successfully");
    }

     // update movie
    @PutMapping ("/update")
    // @PatchMapping ( value = "/update", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> updateMovie(
        @RequestParam ("id") Long id , 
        @RequestParam("newMovieName") String movieName,
            @ModelAttribute("newPoster") MultipartFile poster,
            @RequestParam("newPrice") Long price,
            @RequestParam("newLanguage") String language , 
            @RequestParam("newTime")  LocalDateTime time
        ) throws IOException {

               
        movieService.updateMovie(id , movieName, poster,language , time);
        return ResponseEntity.ok("Movie added successfully");
    }



    //delete movie
    @DeleteMapping  ("/delete")
    // ( value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> deleteMovie(@RequestParam("movieId")  Long movieId ) throws IOException {

        String isDeleted = movieService.deleteMovie(movieId);
        return ResponseEntity.ok( isDeleted);
    }

     //delete movie
    @DeleteMapping  ("/deleteAll")
    // ( value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> deleteAllMovie() throws IOException {

        String isDeleted = movieService.deleteAllMovie();
        return ResponseEntity.ok( isDeleted);
    }



    ////first call this  then call posterthumbnail
    //// display movie info
    @GetMapping("/displayMovieInfo")
    public ResponseEntity<DisplayMovieResponseDTO> displayMovieInfo( ) {

        DisplayMovieResponseDTO response = movieService.displayMovieInfo();

        return ResponseEntity.ok(response);

    }

    // display posterThumbnailImage
    @GetMapping("/posterThumbnail")
    public ResponseEntity<Resource> showMovieThumbnailImage(@RequestParam("thumbnailUrl") String thumbnailUrl) throws IOException {

        ///extract unique file name from url

        String uniqueThumbnailFileName= thumbnailUrl.substring(thumbnailUrl.lastIndexOf("/") + 1);
        
        // get image from mimio
        ResponseBytes<GetObjectResponse> imageFile = s3StorageService.displayMoviePoster(uniqueThumbnailFileName);
        byte[] data = imageFile.asByteArray();
        ByteArrayResource resource = new ByteArrayResource(data);

        // get content type
        String contentType = imageFile.response().contentType();
        MediaType mediaType = contentType != null
                ? MediaType.parseMediaType(contentType)
                : MediaType.APPLICATION_OCTET_STREAM;

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\" " + resource.getFilename() + "\"")
                .body(resource);
    }

}
