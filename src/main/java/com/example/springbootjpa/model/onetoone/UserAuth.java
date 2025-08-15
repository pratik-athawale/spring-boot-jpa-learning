package com.example.springbootjpa.model.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class UserAuth {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int userAuthId;

    private String userName;
    private String password;
}


