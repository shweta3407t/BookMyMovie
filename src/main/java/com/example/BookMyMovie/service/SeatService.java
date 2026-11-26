package com.example.BookMyMovie.service;

 import com.example.BookMyMovie.repository.MovieRepository;
import com.example.BookMyMovie.repository.SeatRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.models.SeatStatus;

@Service
public class SeatService {

    private SeatStatus seatStatus;

    public SeatService(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }

    @Autowired
    public SeatRepository seatRepository;

    // display seats and store in database
    public Seat[][] displayStoreSeat() {

        int rows = 12;
        int columns = 15;
        Seat[][] seatArray = new Seat[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                String seatNumber = (char) ('A' + i) + String.valueOf(j + 1);
                String seatType = (i <= 5 || j == i) ? "Gold" : " Silver";
                Long price = (long) 500;
                if (seatType.equals("Gold")) {
                    price += 400;
                }

                SeatStatus  status = seatStatus.AVAILABLE;

                seatArray[i][j] = new Seat(seatNumber, seatType, price, status );

            }
        }

        for (Seat[] seats : seatArray) {
            for (Seat seat : seats) {
                
                seatRepository.save( seat);
            }

        }

        return seatArray;

    }

    //book seat
    public void bookSeat(String seatNumber) {
        //get data of this seat
        //status update 

        Seat seatInfo = seatRepository.getElementBySeatNumber(seatNumber);
         seatInfo.setSeatStatus( SeatStatus.BOOKED);


        

        

    }

    //payment 


}
