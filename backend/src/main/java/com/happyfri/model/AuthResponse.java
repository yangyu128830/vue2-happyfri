package com.happyfri.model;

public class AuthResponse {

    private String token;
    private String username;
    private String message;
    private int code;

    // Constructors
    public AuthResponse() {
    }

    public AuthResponse(String token, String username, String message, int code) {
        this.token = token;
        this.username = username;
        this.message = message;
        this.code = code;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}