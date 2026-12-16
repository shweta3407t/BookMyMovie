package com.example.BookMyMovie.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.BookMyMovie.dto.PaginatedSearchResponseDTO;
import com.example.BookMyMovie.dto.SearchResponseDTO;
import com.example.BookMyMovie.models.Movie;
import com.example.BookMyMovie.repository.MovieRepository;

@Service
public class SearchMovieService {

        @Autowired
        public MovieRepository movieRepository;

        // search by keyword
        @Transactional
        public PaginatedSearchResponseDTO searchImagesByKeyWord(String keyWord, Pageable pageable) {

                // code id image with keywird not exist

                Page<Movie> page = movieRepository.findByKeyword(keyWord, pageable);
                System.out.println("page number : " + pageable.getPageNumber());

                List<SearchResponseDTO> movies = page.getContent()
                                .stream()
                                .map(movie -> new SearchResponseDTO(movie.getId(),
                                                movie.getLanguage(),
                                                movie.getMovieDataTime(),
                                                movie.getName(),
                                                movie.getPosterThumbnailUrl(),
                                                movie.getRating()))
                                .collect(Collectors.toList());

                // responde
                PaginatedSearchResponseDTO response = new PaginatedSearchResponseDTO();

                response.setMovies(movies);
                response.setCurrentPage(page.getNumber());
                response.setItemLimit(page.getSize());
                response.setTotalElements(page.getTotalElements());
                response.setTotalPages(page.getTotalPages());
                System.out.println("mumber of page " + page.getTotalPages());
                response.setHasPrevious(page.hasPrevious());
                response.setHasNext(page.hasNext());

                return response;
        }

        // all search
        @Transactional
        public PaginatedSearchResponseDTO searchAllImage(Pageable pageable) {

                Page<Movie> page = movieRepository.findAll(pageable);

                List<SearchResponseDTO> movies = page.getContent()
                                .stream()
                                .map(movie -> new SearchResponseDTO(movie.getId(),
                                                movie.getLanguage(),
                                                movie.getMovieDataTime(),
                                                movie.getName(),
                                                movie.getPosterThumbnailUrl(),
                                                movie.getRating()))
                                .collect(Collectors.toList());

                // responde
                PaginatedSearchResponseDTO response = new PaginatedSearchResponseDTO();

                response.setMovies(movies);
                response.setCurrentPage(page.getNumber());
                response.setItemLimit(page.getSize());
                response.setTotalElements(page.getTotalElements());
                response.setTotalPages(page.getTotalPages());
                response.setHasPrevious(page.hasPrevious());
                response.setHasNext(page.hasNext());

                return response;
        }
}
