package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.service.SeatService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/movie/seat")
public class SeatController {

    @Autowired
    public SeatService seatService;

     @GetMapping("/display")
    public ResponseEntity<Seat[][]> displaySeat() {

        Seat[][] response = seatService.displayStoreSeat();

        return ResponseEntity.ok(response);
    }


    @PostMapping("/booking")
    public ResponseEntity<String> bookSeat(@RequestParam String seatNumber) {
        seatService.bookSeat(seatNumber);

        return ResponseEntity.ok("Seat boooked Successfully");
    }


    // @PostMapping("/payment")
    // public String payment(@RequestBody  String seatNumber ) {
    //     //TODO: process POST request

    //     sea
        
    //     return entity;
    // }
    

    
}
