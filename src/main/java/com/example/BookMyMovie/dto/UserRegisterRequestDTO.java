package com.example.BookMyMovie.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter @AllArgsConstructor 
@NoArgsConstructor
public class UserRegisterRequestDTO {

     private String name ;
    private String password;
    @Column (unique = true)
    private  String email;

}
