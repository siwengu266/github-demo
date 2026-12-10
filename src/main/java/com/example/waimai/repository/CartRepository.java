package com.example.waimai.repository;

import com.example.waimai.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, String> {
    List<Cart> findByUid(String uid);
    Cart findByUidAndPid(String uid, String pid);

    @Transactional
    void deleteByUid(String uid);
}