package com.example.Learning.Controller;

import com.example.Learning.Entity.Student;

import com.example.Learning.service.UserService;
import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class AdditionController {

    @Autowired
private UserService Service;

    @GetMapping("/name")
public User getName(@PathVariable("name") String name) {

    return  Service.getUse(name);
}
}