package com.food.model;

  
import java.sql.Timestamp;
public class User {
 


    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String address;
    private String role;
    private Timestamp createdAt;

    // ── Constructors ──────────────────────────
    public User() {}

    public User(String name, String email, String password,
                String phone, String address, String role) {
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.phone    = phone;
        this.address  = address;
        this.role     = role;
    }

    // ── Getters ───────────────────────────────
    public int       getUserId()    { return userId; }
    public String    getName()      { return name; }
    public String    getEmail()     { return email; }
    public String    getPassword()  { return password; }
    public String    getPhone()     { return phone; }
    public String    getAddress()   { return address; }
    public String    getRole()      { return role; }
    public Timestamp getCreatedAt() { return createdAt; }

    // ── Setters ───────────────────────────────
    public void setUserId(int userId)          { this.userId    = userId; }
    public void setName(String name)           { this.name      = name; }
    public void setEmail(String email)         { this.email     = email; }
    public void setPassword(String password)   { this.password  = password; }
    public void setPhone(String phone)         { this.phone     = phone; }
    public void setAddress(String address)     { this.address   = address; }
    public void setRole(String role)           { this.role      = role; }
    public void setCreatedAt(Timestamp t)      { this.createdAt = t; }
}

