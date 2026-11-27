package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.service.SeatService;

import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/movie/seat")
  @CrossOrigin(origins = "*")

public class SeatController {

    @Autowired
    public SeatService seatService;

    @GetMapping("/display")
    public ResponseEntity<Seat[][]> displaySeat(LocalDateTime movieDateTime) {

        Seat[][] response = seatService.displayAndStoreSeat(movieDateTime);

        return ResponseEntity.ok(response);
    }

    // book seat
    @PostMapping("/booking")
    public ResponseEntity<String> bookSeat(@RequestParam String seatNumber, LocalDateTime movieDateTime) {
        seatService.bookSeat(seatNumber, movieDateTime);

        return ResponseEntity.ok("Seat boooked Successfully");
    }

    // cancel seat
    @PostMapping("/cancel")
    public ResponseEntity<String> cancelSeat(@RequestParam String seatNumber, LocalDateTime movieDateTime) {
        seatService.cancelSeat(seatNumber, movieDateTime);

        return ResponseEntity.ok("Seat boooked Successfully");
    }

}
