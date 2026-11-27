package com.example.BookMyMovie.service;

import com.example.BookMyMovie.repository.SeatRepository;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.models.SeatStatus;

@Service
public class SeatService {

    @Autowired
    public SeatRepository seatRepository;

    // display seats and store in database
    public Seat[][] displayAndStoreSeat(LocalDateTime movieDateTime) {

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

                LocalDateTime currentDateTime = LocalDateTime.now();
                SeatStatus status;

                // if (currentDateTime.isAfter(movieDateTime)) {
                //     status = SeatStatus.LOCKED;
                // }
                status = SeatStatus.AVAILABLE;

                seatArray[i][j] = new Seat(seatNumber, seatType, price, status);

            }
        }

        //
        for (Seat[] seats : seatArray) {
            for (Seat seat : seats) {

                seatRepository.save(seat);
            }

        }

        return seatArray;

    }

    // book seat
    public Boolean bookSeat(Long id, LocalDateTime movieDateTime) {
        // get data of this seat
        // status update

        Seat seatInfo = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("movie does bot exist "));

        System.out.println("seat info  111" + seatInfo.getSeatStatus());

        if (seatInfo.getSeatStatus() == SeatStatus.AVAILABLE) {
            seatInfo.setSeatStatus(SeatStatus.BOOKED);
            seatRepository.save(seatInfo);
               System.out.println("seat info 222" + seatInfo.getSeatStatus() + "," + seatInfo.getSeatNumber());
            return  true;
        }

 
        return false;

    }

    // cancel seat
    public void cancelSeat(String seatNumber, LocalDateTime movieDateTime) {

        Seat seatInfo = seatRepository.findBySeatNumber(seatNumber);

        LocalDateTime currentDateTime = LocalDateTime.now();

        if (currentDateTime.isAfter(movieDateTime)) {
            if (seatInfo.getSeatStatus() == SeatStatus.BOOKED) {

                seatInfo.setSeatStatus(SeatStatus.AVAILABLE);
            }
        }

    }

    // payment

}
