package com.example.appospitalandroid.model;

public class User {
    private final String email;
    private final String password;
    private final int type;

    public User(String email, String password, int type) {
        this.email = email;
        this.password = password;
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getType() {
        return type;
    }
}
