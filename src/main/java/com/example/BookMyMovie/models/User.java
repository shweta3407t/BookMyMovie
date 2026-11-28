package com.example.BookMyMovie.models;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
@Entity 
public class User {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String name ;
    private String password;
    @Column (unique = true)
    private  String email;


@ManyToMany 
@JoinTable (
    name="user_role" , 
     joinColumns =@JoinColumn (name="user_id") ,
     inverseJoinColumns = @JoinColumn (name="role_id")

)
    private  Set<Role> roles=new HashSet<>();


  

    

}
