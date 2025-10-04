package com.practice.myFirstProject.controllers;

import com.practice.myFirstProject.entities.UserEntity;
import com.practice.myFirstProject.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServices userServices;

    @GetMapping
    public List<UserEntity> getUsers() {
        return userServices.getAllUsers();
    }

    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity userEntity) {
        return userServices.saveUser(userEntity);
    }

}
