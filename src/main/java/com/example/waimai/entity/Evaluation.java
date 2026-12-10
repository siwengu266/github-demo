package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "evaluation")
public class Evaluation {
    @Id
    @Column(name = "rec_id", length = 14)
    private String recId;

    @Column(length = 16)
    private String oid;

    @Column(length = 12)
    private String rid;

    @Column(precision = 2, scale = 1)
    private BigDecimal score;

    @Column(length = 200)
    private String evaltext;

    @Column(length = 200)
    private String complain;

    @Column(length = 8)
    private String cstate;

    @Column(name = "create_time")
    private LocalDateTime createTime;
}