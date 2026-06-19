package com.example.Learning.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Entity
@Data
public class Student {


    @Id
    private int id;

    @NotBlank(message = "Name is Required")

    private String name;
    @NotBlank(message = "Name is Required")
    private String email;

    public Student() {
    }

}
