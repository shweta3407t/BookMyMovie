package com.example.BookMyMovie.models;

import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class CustomUserDetails implements  UserDetails{
    User user= new User();
    public CustomUserDetails(User user){
        this.user=user;
    }

    public  CustomUserDetails(){};

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       return user.getRoles()
       .stream()
       .map( role -> new SimpleGrantedAuthority( role.getRoleName())).toList();
    }

    @Override
    public @Nullable String getPassword() {
         return user.getPassword();
    }

    @Override
    public String getUsername() {
         return user.getName();
    }
 

    
}
