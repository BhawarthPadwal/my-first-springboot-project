package com.practice.myFirstProject.services;

import com.practice.myFirstProject.entities.UserEntity;
import com.practice.myFirstProject.repository.CustomRepository;
import com.practice.myFirstProject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class UserServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomRepository customRepository;

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity saveUser(UserEntity userEntity) {
        return userRepository.save(userEntity);
    }

    public List<UserEntity> getByName(String name) {
        return userRepository.findByName(name);
    }

    public List<UserEntity> getUsersGreaterThan(int age) {
        return customRepository.findUsersOlderThan(age);
    }

    public UserEntity getUserByEmail(String email) {
        return customRepository.findByEmail(email);
    }

    public List<UserEntity> getAllByNative() {
        return userRepository.getAllByNative();
    }

    public List<UserEntity> getByNameAge(String name, Integer age) {
        return customRepository.findUsersByCriteria(name, age);
    }

    public Page<UserEntity> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }



}
