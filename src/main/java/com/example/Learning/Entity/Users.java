package com.example.Learning.Entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;

}
