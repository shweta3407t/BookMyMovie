package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.service.SeatService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController
@RequestMapping("/api/movie/seat")
@CrossOrigin(origins = "*")

public class SeatController {

    @Autowired
    public SeatService seatService;

    @GetMapping("/display")
    public ResponseEntity<Seat[][]> displaySeat(@RequestParam("movieDateTime") LocalDateTime movieDateTime) {

        Seat[][] response = seatService.displayAndStoreSeat(movieDateTime);

        return ResponseEntity.ok(response);
    }

    // book seat
    @PutMapping("/booking")
    public ResponseEntity<String> bookSeat(
            // @RequestParam("seatNumber") String seatNumber,
            @RequestParam("movieDateTime") LocalDateTime movieDateTime,
            @RequestParam("id") Long id) {
        Boolean isSeatBooked = seatService.bookSeat(id, movieDateTime);

        if (isSeatBooked) {
            return ResponseEntity.ok("seat booked successfully");
        }

        return ResponseEntity.ok(" seat not booked");
    }

    // cancel seat
    @PutMapping("/cancel")
    public ResponseEntity<String> cancelSeat(@RequestParam String seatNumber, LocalDateTime movieDateTime) {
        seatService.cancelSeat(seatNumber, movieDateTime);

        return ResponseEntity.ok("seat canceled succcesssfully");
    }

}
