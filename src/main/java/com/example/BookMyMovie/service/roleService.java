package com.example.BookMyMovie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.models.Role;
import com.example.BookMyMovie.repository.RoleRepository;

@Service 
public class roleService {

    @Autowired 
    public RoleRepository roleRepository;

//add role
    public void addRole(String role){
        Role newRole = new Role();
        newRole.setRoleName(role);
        roleRepository.save(newRole);
    }


//delete role
     public void deleteRole( Long id ){
       roleRepository.deleteById(id);
        
    }

//delete all role
     public void deleteAllRole(String role){
      roleRepository.deleteAll();
    }

}
