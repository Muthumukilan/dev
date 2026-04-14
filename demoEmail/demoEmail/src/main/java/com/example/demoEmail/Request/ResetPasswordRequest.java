package com.example.demoEmail.Request;

public class ResetPasswordRequest {
    String username;
    String password;
    public ResetPasswordRequest() {
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ResetPasswordRequest(String username, String password) {
        this.username = username;
        this.password=password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
