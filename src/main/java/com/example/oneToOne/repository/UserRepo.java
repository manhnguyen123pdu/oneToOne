package com.example.oneToOne.repository;

import com.example.oneToOne.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface UserRepo extends JpaRepository<User, Integer> {
}
