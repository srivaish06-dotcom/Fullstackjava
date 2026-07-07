package com.example.database.controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class DatabaseSecurityController {
  @GetMapping("/data")
    public String data(){
        return "DATA";
    }
    @GetMapping("/auth/name")
    public String name(){
        return "Vaishnavi";
    }
    @GetMapping("/Department")
    public String department(){
        return "CSE";
    }
    @GetMapping("/it/des")
    public String destination(){
        return "Destination";
    }
    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token){
        return token;
    }  
}
