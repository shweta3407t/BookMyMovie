package com.example.BookMyMovie.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    public Seat findBySeatNumber(String seatNumber);

    public List<Seat> findAllByMovieId(Long movieId);

}
