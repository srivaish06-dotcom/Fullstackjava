package com.example.database.service;

import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.database.entity.DatabaseEntity;
import com.example.database.repository.DatabaseRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class DatabaseService {
  
@Value("$(secret)")
private String secret;
@Value("${jwt.exp}")
private long exp;


    @Autowired
    DatabaseRepository stuRepo;

    @Autowired
    public PasswordEncoder passwordEncoder;


    public DatabaseEntity  saveData (DatabaseEntity data){
        String BycrpPass=passwordEncoder.encode(data.getPassword());
        data.setPassword(BycrpPass);

        return stuRepo.save(data);
    }
    public DatabaseEntity getDataById(int id) {

    return stuRepo.findById(id).orElseThrow(() -> new RuntimeException("Data not found with id: " + id));
}
   public List<DatabaseEntity>getAllData(){
    return stuRepo.findAll();
   } 

   public DatabaseEntity getUserDetails (int id){
     return stuRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found"));
   }

   public DatabaseEntity updateDatabase(int id,DatabaseEntity data){
    DatabaseEntity viewData=stuRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found"));

    viewData.setId(data.getId());
    viewData.setName(data.getName());
    viewData.setDepartment(data.getDepartment());
    viewData.setDestination(data.getDestination());
    viewData.setCgpa(data.getCgpa());
    viewData.setGmail(data.getGmail());

    return stuRepo.save(viewData);
   }
   
   public DatabaseEntity getDelete(int id){

    DatabaseEntity stu=stuRepo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found"));
    stuRepo.delete(stu);
    return stu;
   }
  //to generate JWT token 
   public String generateToken(String email){
    return Jwts.builder()
                    .subject(email)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis()+exp))
                    .signWith(getKeys())
                    .compact();
   }
private Key getKeys(){
    return Keys.hmacShaKeyFor(secret.getBytes());
}

}
