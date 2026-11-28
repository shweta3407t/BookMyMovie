package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController 
@RequestMapping ("api/movie/user")
public class UserController {

    @Autowired 
    public  UserService userService;

    @PostMapping("/add")
    public String addUser(
        @RequestParam("name")  String name , 
        @RequestParam("password") String password ,
        @RequestParam("email")  String email,
    @RequestParam("role") String role ) {
         
        userService.addUser(name, password, email , role );

        return "usr added successfully";
    }

    @PutMapping("path/{id}")
    public String putMethodName( 
          @RequestParam("name")  String name , 
        @RequestParam("password") String password ,
        @RequestParam("email")  String email
    ) {
       userService.updateUser(name, password, email);
        return  "user updated successfully";
    }


    @DeleteMapping ("path")
    public String  delete(@RequestParam Long id) {
        userService.deleteUser(id);
        return new String("User deleted ");
    }
    
    

    @GetMapping("path")
    public String deleteAllUser( ) {
        userService.deleteAllUser();
        return new String("All user deleted ");
    }
    


}
