package com.practice.myFirstProject.controllers;

import com.practice.myFirstProject.entities.UserEntity;
import com.practice.myFirstProject.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    @GetMapping("/search")
    public List<UserEntity> getByName(@RequestParam String name) {
        return userServices.getByName(name);
    }

    @GetMapping("/older-than")
    public List<UserEntity> getUserOlderThan(@RequestParam int age) {
        return userServices.getUsersGreaterThan(age);
    }

    @GetMapping("get-by-email")
    public UserEntity getByEmail(@RequestParam String email) {
        return userServices.getUserByEmail(email);
    }

    @GetMapping("get-all")
    public List<UserEntity> getAll() {
        return userServices.getAllByNative();
    }

    @GetMapping("search-api")
    public List<UserEntity> searchUsers(@RequestParam(required = false) String name, @RequestParam(required = false) Integer age) {
        return userServices.getByNameAge(name, age);
    }

    @GetMapping("pagination-sorting")
    public Page<UserEntity> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return userServices.findAll(pageable);
    }
}
