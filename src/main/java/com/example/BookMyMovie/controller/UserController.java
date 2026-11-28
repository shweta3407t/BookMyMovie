package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.service.JwtService;
import com.example.BookMyMovie.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/movie/user")
public class UserController {

    @Autowired
    public UserService userService;

    @Autowired
    public AuthenticationManager authenticationManager;

    @Autowired
    public JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestParam("name") String name,
            @RequestParam("password") String password,
            @RequestParam("email") String email) {

        userService.register(name, password, email);

        return ResponseEntity.ok("user register successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam("name") String name,
            @RequestParam("password") String password) {

        Authentication authenticationRequest = UsernamePasswordAuthenticationToken
                .unauthenticated(name, password);

        Authentication authentication = authenticationManager.authenticate(authenticationRequest);

        String token = jwtService.generateToken(authentication);

        return ResponseEntity.ok("YOUR JWT TOKEN : " + token);
    }

    @PutMapping("/update")
    public String putMethodName(
            @RequestParam("name") String name,
            @RequestParam("password") String password,
            @RequestParam("email") String email) {
        userService.updateUser(name, password, email);
        return "user updated successfully";
    }

    @DeleteMapping("deleteUser")
    public String delete(@RequestParam Long id) {
        userService.deleteUser(id);
        return new String("User deleted ");
    }

    @DeleteMapping("deleteAllUser")
    public String deleteAllUser() {
        userService.deleteAllUser();
        return new String("All usDeleteMappinger deleted ");
    }

}
