package com.example.BookMyMovie.service;
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.Role;
import com.example.BookMyMovie.models.User;
import com.example.BookMyMovie.repository.RoleRepository;
import com.example.BookMyMovie.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;

    @Autowired
    public  PasswordEncoder passwordEncoder;

    @Autowired
    public RoleRepository roleRepository;

    // add
    public void  register(String name, String password, String email ) {
        User user = new User();
        user.setName(name);
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        user.setEmail(email);

        Role role = roleRepository.findByRoleName("ROLE_USER").
        orElseThrow(() -> new RuntimeException(" role does bot exist ")) ;

        user.getRoles().add(role);
 
         userRepository.save(user);
    }

    // update
    public void updateUser(String name, String password, String email) {

        User user = new User();
        user.setName(name);
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        user.setEmail(email);
        userRepository.save(user);
    }

    // delete
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // delete all
    public void deleteAllUser() {
        userRepository.deleteAll();
    }
}
