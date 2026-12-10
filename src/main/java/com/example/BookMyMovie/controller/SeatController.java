package com.example.BookMyMovie.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.service.SeatService;

@RestController
@RequestMapping("/api/movie/seat")
@CrossOrigin(origins = "*")

public class SeatController {

    @Autowired
    public SeatService seatService;

    @GetMapping("/display")
    public ResponseEntity<Seat[][]> displaySeat() {

        Seat[][] response = seatService.displaySeat();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/store")
    public ResponseEntity<String> storeSeat() {

        seatService.storeSeat();

        return ResponseEntity.ok("store seat success fully");
    }

    // book seat
    @PutMapping("/booking")
    public ResponseEntity<String> bookSeat(@RequestParam("id") Long id) {
        System.out.println("id --->>" + id);
        Boolean isSeatBooked = seatService.bookSeat(id);

        if (isSeatBooked) {
            return ResponseEntity.ok("seat booked successfully");
        }

        return ResponseEntity.ok(" seat not booked");
    }

    // cancel seat
    @PutMapping("/cancel")
    public ResponseEntity<String> cancelSeat(@RequestParam Long id) {
        Boolean isCancled = seatService.cancelSeat(id);
        if (isCancled) {
            return ResponseEntity.ok("seat canceled succcesssfully");
        }

        return ResponseEntity.ok("seat not canceled");
    }

}
