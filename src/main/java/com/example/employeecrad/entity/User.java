package com.example.employeecrad.entity;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "users")
public class User {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(unique = true, nullable = false)
    private String username;
 
    @Column(nullable = false)
    private String password; // stored as BCrypt hash
 
    private String role; // "ADMIN" or "USER"
 
    public User() {}
 
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
 
    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }
    public String getUsername()            { return username; }
    public void setUsername(String u)      { this.username = u; }
    public String getPassword()            { return password; }
    public void setPassword(String p)      { this.password = p; }
    public String getRole()                { return role; }
    public void setRole(String role)       { this.role = role; }
}
 