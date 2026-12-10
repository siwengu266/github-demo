package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @Column(length = 16)
    private String oid;

    @Column(length = 12)
    private String uid;

    @Column(length = 12)
    private String rid;

    @Column(length = 10)
    private String mid;

    @Column(length = 100)
    private String address;

    @Column(length = 16)
    private String ostate;

    @Column(length = 8)
    private String paystate;

    @Column(length = 6)
    private String fetchcode;

    @Column(name = "order_time")
    private LocalDateTime orderTime;

    @Transient // 用于前端展示订单总金额，不映射到数据库
    private BigDecimal totalAmount;
}