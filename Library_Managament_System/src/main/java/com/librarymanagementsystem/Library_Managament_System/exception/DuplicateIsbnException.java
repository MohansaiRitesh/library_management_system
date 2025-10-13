package com.librarymanagementsystem.Library_Managament_System.exception;

public class DuplicateIsbnException extends RuntimeException{
    public DuplicateIsbnException(String message){
        super(message);
    }
}