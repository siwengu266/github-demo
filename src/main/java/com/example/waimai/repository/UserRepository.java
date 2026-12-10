package com.example.waimai.repository;

import com.example.waimai.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByPhone(String phone);
}