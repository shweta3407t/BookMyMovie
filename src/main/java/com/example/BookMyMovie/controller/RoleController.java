package com.example.BookMyMovie.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.service.RoleService;

@RestController
@RequestMapping("api/movie/role")
@CrossOrigin(origins = "*")
public class RoleController {

    @Autowired
    public RoleService roleService;

    @PostMapping("/add")
    public ResponseEntity<String> addRole(@RequestParam("role") String name) {
        roleService.addRole(name);
        return ResponseEntity.ok("role added");
    }

}
