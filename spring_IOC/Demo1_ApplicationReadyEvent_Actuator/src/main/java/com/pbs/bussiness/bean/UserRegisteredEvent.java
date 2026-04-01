package com.pbs.bussiness.bean;

public class UserRegisteredEvent {

    private String email;
    private String username;

    public UserRegisteredEvent(String email, String username) {
        this.email = email;
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }
}
