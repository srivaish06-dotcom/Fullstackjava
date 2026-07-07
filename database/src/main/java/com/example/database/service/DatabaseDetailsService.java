package com.example.database.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.stereotype.Service;

import com.example.database.entity.DatabaseEntity;
import com.example.database.exception.Databasenotfound;
import com.example.database.repository.DatabaseRepository;

@Service
public class DatabaseDetailsService implements UserDetailsService {
    @Autowired
    DatabaseRepository repo;

    public UserDetails loadUserByUsername(String email)throws DataBaseNotFound{
        DatabaseEntity userData=repo.findByEmail(email).orElsethrow(()->DataBaseNotFound("Database not found"));
        return userData.build();
                        .name(userData.getName())
                        .email(userData.getGmail())
                        .address(userData.getAddress())
                        .build();
    }


}
