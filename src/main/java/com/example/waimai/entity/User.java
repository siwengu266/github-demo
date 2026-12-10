package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user") // 严格对应你数据库里的 user 表
public class User {
    @Id
    @Column(length = 12)
    private String uid;

    @Column(length = 11, unique = true)
    private String phone;

    @Column(length = 32)
    private String password;

    @Column(length = 20)
    private String uname;

    @Column(length = 50)
    private String token;

    @Column(name = "reg_time") // 映射下划线字段名
    private LocalDateTime regTime;

    @Column(name = "addr_name", length = 50)
    private String addrName;

    @Column(name = "point_x")
    private Float pointX;

    @Column(name = "point_y")
    private Float pointY;
}