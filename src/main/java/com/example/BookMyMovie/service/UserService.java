package com.example.BookMyMovie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.User;
import com.example.BookMyMovie.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    public UserRepository userRepository;

    // add
    public void  addUser(String name, String passwor, String email) {
        User user = new User();
        user.setName(name);
        user.setPassword(passwor);/// encode this passwoe before save in db
        user.setEmail(email);

        userRepository.save(user);
       
    }

    // update
    public void  updateUser(String name, String passwor, String email) {

        User user = new User();
        user.setName(name);
        user.setPassword(passwor);/// encode this passwoe before save in db
        user.setEmail(email);

        userRepository.save(user);
       
    }

    // delete
    public void  deleteUser(Long id) {

        userRepository.deleteById(id);
         
    }

    // delete all
    public void  deleteAllUser() {

        userRepository.deleteAll();
         
    }
}
