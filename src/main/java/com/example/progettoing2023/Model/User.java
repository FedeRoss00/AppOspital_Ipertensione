package com.example.progettoing2023.Model;

public class User {
        private String email;
        private String password;
        private boolean type;

    public User(String email, String password, boolean type){
        this.email = email;
        this.password = password;
        this.type = type;
    }

    public String getEmail() {return this.email;}
    public String getPassword() {return this.password;}
    public boolean getType(){return this.type;}
}
