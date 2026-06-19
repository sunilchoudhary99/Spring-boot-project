package com.example.Learning.Repository;

import com.example.Learning.Entity.Student;
import com.example.Learning.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Student, String> {


    Users findByName(String name);
}
