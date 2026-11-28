package com.example.BookMyMovie.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyMovie.models.Role;

public interface  RoleRepository  extends  JpaRepository<Role , Long >{

    Optional<Role>  findByRoleName(String  roleName);

    public Boolean existsByRoleName(String roleName);
}
