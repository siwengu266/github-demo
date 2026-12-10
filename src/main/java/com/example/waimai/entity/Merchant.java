package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "merchant")
public class Merchant {
    @Id
    @Column(length = 10)
    private String mid;

    @Column(length = 40)
    private String mname;

    @Column(name = "mpos_x")
    private Float mposX;

    @Column(name = "mpos_y")
    private Float mposY;

    @Column(name = "business_state", length = 8)
    private String businessState;
}