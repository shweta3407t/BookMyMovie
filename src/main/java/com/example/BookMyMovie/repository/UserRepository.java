package com.example.BookMyMovie.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.User;

public interface  UserRepository  extends JpaRepository<User , Long >{
    @EntityGraph (attributePaths = "roles")
    Optional<User> findByName(String name);

}
