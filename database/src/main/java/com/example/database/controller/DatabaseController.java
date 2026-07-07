package com.example.database.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.database.entity.DatabaseEntity;
import com.example.database.service.DatabaseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/database")
public class DatabaseController {

@Autowired
 DatabaseService stuSer;   
  
private final JwtService jwtService;
private final AuthenticationManager authManager;
private final AuthService authService;

DatabaseController(JwtService jwtService,AuthenticationManager authManager,AuthService authService){
   this.jwtService=jwtService;
   this.authManager=authManager;                           
   this.authService=authService;
}

@PostMapping("/PostData")
 public DatabaseEntity  saveData(@Valid @RequestBody DatabaseEntity data){
    return stuSer.saveData(data);
 }
 @GetMapping("/GET")
 public List<DatabaseEntity>getData(){
    return stuSer.getAllData();
 }
@GetMapping("/GetData/{id}")
 public DatabaseEntity getUser(@PathVariable int id){
   return stuSer.getDataById(id);
 }
 @GetMapping("/get/{id}")
 public ResponseEntity<?>getUserData(@PathVariable int id){
   try{
      DatabaseEntity getData=stuSer.getUserDetails(id);
      return ResponseEntity.ok(getData);
   }
   catch(Exception e){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
   }
 }
 

 @PutMapping("/put/{id}")
 public DatabaseEntity updateData(@PathVariable int id, @RequestBody DatabaseEntity data){
   return stuSer.updateDatabase(id,data);
 }

 @DeleteMapping("/delete/{id}")
 public ResponseEntity<?>getDeleteData(@PathVariable int id){
   try{
      DatabaseEntity getData=stuSer.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
   }
   catch(Exception e){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
   }
 }
 @PostMapping("/get/gmail")
 public String generateTokens(@RequestParam ("null") String gmail){
   return stuSer.generateToken(gmail);
 }
}
