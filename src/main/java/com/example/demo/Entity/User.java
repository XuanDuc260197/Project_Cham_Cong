package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table
public class User {
    private Integer Id;
    private String userName;
    private String Email;
    private String Password;
    private Enum Role;
}
