package org.example.hackathon.exception;

public class PatientExist extends RuntimeException{
    public PatientExist(String message){
        super(message);
    }
}
