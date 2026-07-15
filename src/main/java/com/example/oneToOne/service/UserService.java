package com.example.oneToOne.service;

import com.example.oneToOne.entity.User;
import com.example.oneToOne.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public List<User> getAll(){
        return userRepo.findAll();
    }
}
