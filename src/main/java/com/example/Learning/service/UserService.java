package com.example.Learning.service;

import com.example.Learning.Entity.Student;
import com.example.Learning.Entity.Users;
import com.example.Learning.Repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {


@Autowired
    UserRepository userRepository;

public Users getUse(St) {

    return     userRepository.findByName();


}


}
