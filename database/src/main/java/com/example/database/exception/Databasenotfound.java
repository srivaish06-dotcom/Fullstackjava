package com.example.database.exception;

public class Databasenotfound extends RuntimeException{
    public Databasenotfound(String text){
        super(text);
    }
}
