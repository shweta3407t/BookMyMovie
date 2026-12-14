package com.example.BookMyMovie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.BookMyMovie.models.Role;
import com.example.BookMyMovie.repository.RoleRepository;

@Service
public class RoleService {

    @Autowired
    public RoleRepository roleRepository;

    // add role
    @Transactional
    public void addRole(String role) {
        Role newRole = new Role();
        newRole.setRoleName(role);
        roleRepository.save(newRole);
    }

    // delete role
    @Transactional
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);

    }

    // delete all role
    @Transactional
    public void deleteAllRole(String role) {
        roleRepository.deleteAll();
    }

}
