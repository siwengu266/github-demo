package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cart")
public class Cart {
    @Id
    @Column(name = "cart_id", length = 14)
    private String cartId;

    @Column(length = 12)
    private String uid;

    @Column(length = 10)
    private String pid;

    @Column(name = "buy_num")
    private Integer buyNum;
}