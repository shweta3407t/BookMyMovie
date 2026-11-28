package com.example.BookMyMovie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.User;

public interface  UserRepository  extends JpaRepository<User , Long >{

}
