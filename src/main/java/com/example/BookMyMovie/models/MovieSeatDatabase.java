// package com.example.BookMyMovie.models;

// import jakarta.persistence.Entity;
// import jakarta.persistence.FetchType;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class MovieSeatDatabase {
// @Id
// @GeneratedValue(strategy = GenerationType.IDENTITY)
// private Long id;

// @ManyToOne(fetch = FetchType.EAGER)
// @JoinColumn(name = "seat_id", nullable = false)
// private Seat seatForMovie;

// @ManyToOne(fetch = FetchType.EAGER)
// @JoinColumn(name = "movie_id", nullable = false)
// private Movie movie;

// public MovieSeatDatabase() {
// }

// }
