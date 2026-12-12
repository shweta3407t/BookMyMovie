package com.example.BookMyMovie.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.BookMyMovie.models.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

   @Query(value = """
         SELECT DISTINCT p
         FROM Movie p
         WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(p.language) LIKE LOWER(CONCAT('%', :keyword, '%'))

         """, countQuery = """
         SELECT COUNT(DISTINCT p)
         FROM Movie p

         WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(p.language) LIKE LOWER(CONCAT('%', :keyword, '%'))
         """)
   Page<Movie> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

   @Override
   Page<Movie> findAll(Pageable pageable);

}
