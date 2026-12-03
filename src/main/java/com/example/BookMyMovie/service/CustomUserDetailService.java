// package com.example.BookMyMovie.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import
// org.springframework.security.core.userdetails.UsernameNotFoundException;
// import org.springframework.stereotype.Service;

// import com.example.BookMyMovie.models.CustomUserDetails;
// import com.example.BookMyMovie.models.User;
// import com.example.BookMyMovie.repository.UserRepository;

// @Service
// public class CustomUserDetailService implements UserDetailsService {

// @Autowired
// public UserRepository userRepository;

// @Override
// public UserDetails loadUserByUsername(String username) throws
// UsernameNotFoundException {
// User user = userRepository.findByName(username)
// .orElseThrow( ()-> new UsernameNotFoundException( "User not found")) ;

// return new CustomUserDetails(user);

// }

// }
