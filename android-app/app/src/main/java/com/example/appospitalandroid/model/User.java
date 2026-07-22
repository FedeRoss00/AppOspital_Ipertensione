package com.example.appospitalandroid.model;

public class User {
    private final String email;
    private final int type;

    public User(String email, int type) {
        this.email = email;
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public int getType() {
        return type;
    }
}
