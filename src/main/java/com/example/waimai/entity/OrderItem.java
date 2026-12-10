package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @Column(name = "item_id", length = 14)
    private String itemId;

    @Column(length = 16)
    private String oid;

    @Column(length = 10)
    private String pid;

    private Integer num;

    @Column(name = "item_price", precision = 10, scale = 2)
    private BigDecimal itemPrice;
}