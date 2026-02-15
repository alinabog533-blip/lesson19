package com.lesson.lesson.models;

public class User {
    private Long id;
    private String username;
    private String email;
    private String Password;
    private int role;
    private boolean enabled;


    public User(Long id, String username, String email, String password, int role, boolean enabled) {
        this.id = id;
        this.username = username;
        this.email = email;
        Password = password;
        this.role = role;
        this.enabled = enabled;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
