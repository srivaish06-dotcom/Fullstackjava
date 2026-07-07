package com.example.database.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.database.entity.DatabaseEntity;
import com.example.database.repository.DatabaseRepository;

@Service
public class AuthService {
   private final PasswordEncoder  encode;
   private final DatabaseRepository repo;
   public AuthService (PasswordEncoder encode,DatabaseRepository repo){
    this.encode=encode;
    this.repo=repo;
   }
   public DatabaseEntity register(DatabaseEntity stu){
    stu.setPassword(encode.encode(stu.getPassword()));
    return repo.save(stu);
   }
}
