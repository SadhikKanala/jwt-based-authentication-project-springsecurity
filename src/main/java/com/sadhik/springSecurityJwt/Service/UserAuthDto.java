package com.sadhik.springSecurityJwt.Service;

public class UserAuthDto {
    
    private String username;
    private String message;

    public UserAuthDto(String username, String message) {
        this.username = username;
        this.message = message;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;   
}}
