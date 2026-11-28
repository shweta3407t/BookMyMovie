package com.example.BookMyMovie.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    @PostMapping("/register")
    public  ResponseEntity<String>  register(
        @RequestParam("name")  String name , 
        @RequestParam("password") String password ,
        @RequestParam("email")  String email,
    @RequestParam("role") String role ) {
         
        userService.addUser(name, password, email , role );

        return  ResponseEntity.ok( "usr added successfully");
    }

    @PutMapping("/update")
    public String putMethodName( 
          @RequestParam("name")  String name , 
        @RequestParam("password") String password ,
        @RequestParam("email")  String email
    ) {
       userService.updateUser(name, password, email);
        return  "user updated successfully";
    }


    @DeleteMapping ("deleteUser")
    public String  delete(@RequestParam Long id) {
        userService.deleteUser(id);
        return new String("User deleted ");
    }
    
    

    @DeleteMapping ("deleteAllUser")
    public String deleteAllUser( ) {
        userService.deleteAllUser();
        return new String("All usDeleteMappinger deleted ");
    }
    


}
