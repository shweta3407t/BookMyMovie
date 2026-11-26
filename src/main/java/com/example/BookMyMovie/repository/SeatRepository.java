package com.example.BookMyMovie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.Seat;

public interface SeatRepository extends JpaRepository< Seat , Long> {
    public  Seat getElementBySeatNumber(String seatNumber);

}
