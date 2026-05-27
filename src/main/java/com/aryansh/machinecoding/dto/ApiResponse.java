package com.aryansh.machinecoding.dto;

public class ApiResponse {
    private final String returnMessage;

    public ApiResponse(String message){
        this.returnMessage = message;
    }

    public String getMessage(){
        return returnMessage;
    }
}
