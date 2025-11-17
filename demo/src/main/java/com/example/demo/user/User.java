package com.example.demo.user;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    private String name;
    private String email;
    private String role;
    private String password;

    @ManyToOne
    @JoinColumn(name="manager")
    private User manager;

    @OneToMany(mappedBy="manager")
    private Set<User> minions = new HashSet<>();

    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.password = password;
    }
    
}
