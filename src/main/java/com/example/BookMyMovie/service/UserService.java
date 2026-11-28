package com.example.BookMyMovie.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.Role;
import com.example.BookMyMovie.models.User;
import com.example.BookMyMovie.repository.RoleRepository;
import com.example.BookMyMovie.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;

    // @Autowired
    // public PasswordEncoder passwordEncoder;

    @Autowired
    public RoleRepository roleRepository;

    // add
    public void addUser(String name, String password, String email, String userRole) {
        User user = new User();
        user.setName(name);
        // String encodedPassword = passwordEncoder.encode(password);
        user.setPassword("encodedPassword");
        user.setEmail(email);

        Role role = new Role();
        if (!roleRepository.existsByRoleName(userRole)) {
            role.setRoleName(userRole);
            roleRepository.save(role);
        }

        user.setRole(userRole);
        // add role in user
        userRepository.save(user);
    }

    // update
    public void updateUser(String name, String password, String email) {

        User user = new User();
        user.setName(name);
        // String encodedPassword = passwordEncoder.encode(password);
        user.setPassword("encodedPassword");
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
