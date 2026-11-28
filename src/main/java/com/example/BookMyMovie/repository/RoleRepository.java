package com.example.BookMyMovie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.Role;

public interface  RoleRepository  extends  JpaRepository<Role , Long >{

    public Boolean existsByRoleName(String  role);
}
