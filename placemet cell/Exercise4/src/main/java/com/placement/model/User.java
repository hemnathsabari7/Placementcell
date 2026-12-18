package com.placement.model;

public class User {

    private int id;
    private String username;
    private String email;
    private String created;

    public User(int id, String username,
                String email, String created) {

        this.id = id;
        this.username = username;
        this.email = email;
        this.created = created;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getCreated() {
        return created;
    }
}