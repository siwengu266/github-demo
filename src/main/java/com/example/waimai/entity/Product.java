package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "product")
public class Product {
    @Id
    @Column(length = 10)
    private String pid;

    @Column(length = 10)
    private String mid;

    @Column(length = 40)
    private String pname;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(length = 100)
    private String pdesc;
}