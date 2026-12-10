package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "rider")
public class Rider {
    @Id
    @Column(length = 12)
    private String rid;

    @Column(length = 11, unique = true)
    private String phone;

    @Column(length = 32)
    private String password;

    @Column(name = "pos_x")
    private Float posX;

    @Column(name = "pos_y")
    private Float posY;

    @Column(precision = 2, scale = 1)
    private BigDecimal score;

    //@Column(precision = 5, scale = 2)
    //private BigDecimal badrate;

    @Column(precision = 10, scale = 2)
    private BigDecimal income;

    @Column(name = "reg_time")
    private LocalDateTime regTime;

    @Column(length = 50)
    private String token;
}