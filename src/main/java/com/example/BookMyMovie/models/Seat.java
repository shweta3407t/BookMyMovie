package com.example.BookMyMovie.models;

 import jakarta.persistence.Entity;
 import jakarta.persistence.EnumType;
 import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
 import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@Entity 
public class Seat {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber;

    private String seatType;

    private  Long price;

    @Enumerated (EnumType.STRING)
    private  SeatStatus seatStatus;

    public Seat(String seatNumber, String seatType, Long price, SeatStatus seatStatus) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.price = price;
        this.seatStatus = seatStatus;
    } 

}
