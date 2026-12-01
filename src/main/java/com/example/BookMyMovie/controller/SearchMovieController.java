package com.example.BookMyMovie.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.dto.PaginatedResponseDTO;
import com.example.BookMyMovie.repository.MovieRepository;
import com.example.BookMyMovie.service.MovieService;

@RestController
@RequestMapping("api/movie/search")
public class SearchMovieController {

    @Autowired
    public MovieService movieService;

    // //search
    // @GetMapping("/keyword")
    // public ResponseEntity<PaginatedResponseDTO> searchImagesByKeyword(
    // @RequestParam("keyword" ) String keyword ,
    // @RequestParam(value = "page" ) int page,
    // @RequestParam(value = "size" ) int size
    // ) {

    // Pageable pageable=PageRequest.of( page , size);

    // System.out.println("search start ");
    // PaginatedResponseDTO results = movieService.searchMovieByKeyWord(keyword ,
    // pageable);
    // System.out.println("serach end");
    // return ResponseEntity.ok(results);

    // }

    // @GetMapping
    // public ResponseEntity<PaginatedResponseDTO > searchAllImage(
    // @RequestParam(value = "page" ) int page,
    // @RequestParam(value = "size" ) int size
    // ) {

    // Pageable pageable=PageRequest.of( page , size ,
    // Sort.by("createdAt").descending());

    // PaginatedResponseDTO results = movieService.searchAllMovie( pageable);
    // return ResponseEntity.ok(results);
    // }
}
