package com.example.database.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class DatabaseEntity {
    @Id
    @Min(value=2,message="id must be 2 digit")
    private int id;
    @Size(min=3,max=20,message="User name must have only 3-20 characters")
    private String name;
    @NotBlank(message="department must have one character")
    private String department;
    private String destination;
    @Max(value=2,message="Cgpa must be 2 digit")
    private int cgpa;
    private String gmail;
    private String password;
    public DatabaseEntity() {
    }
    public DatabaseEntity(@Min(value = 2, message = "id must be 2 digit") int id,
            @Size(min = 3, max = 20, message = "User name must have only 3-20 characters") String name,
            @NotBlank(message = "department must have one character") String department, String destination,
            @Max(value = 2, message = "Cgpa must be 2 digit") int cgpa, String gmail, String password) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.destination = destination;
        this.cgpa = cgpa;
        this.gmail = gmail;
        this.password = password;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public int getCgpa() {
        return cgpa;
    }
    public void setCgpa(int cgpa) {
        this.cgpa = cgpa;
    }
    public String getGmail() {
        return gmail;
    }
    public void setGmail(String gmail) {
        this.gmail = gmail;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
   
 
}
