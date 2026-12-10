package com.example.waimai.repository;

import com.example.waimai.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiderRepository extends JpaRepository<Rider, String> {
    Rider findByPhone(String phone);
}