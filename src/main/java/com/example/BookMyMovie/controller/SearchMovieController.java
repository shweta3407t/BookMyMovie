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

import com.example.BookMyMovie.dto.PaginatedSearchResponseDTO;
import com.example.BookMyMovie.repository.MovieRepository;
import com.example.BookMyMovie.service.MovieService;
import com.example.BookMyMovie.service.SearchMovieService;

@RestController
@RequestMapping("api/movie/search")
public class SearchMovieController {

    @Autowired
    public SearchMovieService searchMovieService;

    // search by ketword
    @GetMapping("/keyword")
    public ResponseEntity<PaginatedSearchResponseDTO> searchImagesByKeyword(
            @RequestParam("keyword") String keyword,
            @RequestParam(value = "page") int page,
            @RequestParam(value = "size") int size) {

        Pageable pageable = PageRequest.of(page, size);

        System.out.println("search start ");
        PaginatedSearchResponseDTO results = searchMovieService.searchImagesByKeyWord(keyword,
                pageable);
        System.out.println("serach end");
        return ResponseEntity.ok(results);

    }

    // search all
    @GetMapping
    public ResponseEntity<PaginatedSearchResponseDTO> searchAllImage(
            @RequestParam(value = "page") int page,
            @RequestParam(value = "size") int size) {

        Pageable pageable = PageRequest.of(page, size);

        PaginatedSearchResponseDTO results = searchMovieService.searchAllImage(pageable);
        return ResponseEntity.ok(results);
    }
}
