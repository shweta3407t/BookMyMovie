package com.example.BookMyMovie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.BookMyMovie.models.Seat;
import com.example.BookMyMovie.models.SeatStatus;
import com.example.BookMyMovie.repository.SeatRepository;

@Service
public class SeatService {

    @Autowired
    public SeatRepository seatRepository;

    // display seats and store in database
    @Transactional
    public void storeSeat(Long movieId) {

        int rows = 12;
        int columns = 15;
        Seat[][] seatArray = new Seat[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                String seatNumber = (char) ('A' + i) + String.valueOf(j + 1);
                String seatType = (i <= 4) ? "Gold" : " Silver";
                Long price = (long) 500;
                if (seatType.equals("Gold")) {
                    price += 400;
                }
                SeatStatus status;
                status = SeatStatus.AVAILABLE;

                seatArray[i][j] = new Seat(seatNumber, seatType, price, status, movieId);

            }
        }

        //
        for (Seat[] seats : seatArray) {
            for (Seat seat : seats) {

                seatRepository.save(seat);
            }
        }

    }

    @Transactional
    public Seat[][] displaySeat(Long movieId) {
        int rows = 12;
        int columns = 15;
        Seat[][] seatArray = new Seat[rows][columns];

        List<Seat> listOfSeat = seatRepository.findAllByMovieId(movieId);

        int index = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {

                if (index < listOfSeat.size()) {
                    Seat seat = listOfSeat.get(index);
                    seatArray[i][j] = new Seat(
                            seat.getId(),
                            seat.getSeatNumber(),
                            seat.getSeatType(),
                            seat.getPrice(),
                            seat.getSeatStatus(),
                            seat.getMovieId());
                    index++;
                }

            }
        }
        return seatArray;
    }

    // book seat
    @Transactional
    public Boolean bookSeat(Long id) {

        Seat seatInfo = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("seat does bot exist "));

        if (seatInfo.getSeatStatus() == SeatStatus.AVAILABLE) {
            seatInfo.setSeatStatus(SeatStatus.BOOKED);
            seatRepository.save(seatInfo);
        }
        return true;
    }

    // cancel seat
    @Transactional
    public Boolean cancelSeat(Long id) {

        Seat seatInfo = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("movie does bot exist "));

        if (seatInfo.getSeatStatus() == SeatStatus.BOOKED) {
            seatInfo.setSeatStatus(SeatStatus.AVAILABLE);
            seatRepository.save(seatInfo);
        }

        return true;
    }

    // payment

}
