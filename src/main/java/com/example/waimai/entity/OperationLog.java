package com.example.waimai.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "operation_log")
public class OperationLog {
    @Id
    @Column(name = "log_id", length = 16)
    private String logId;

    @Column(name = "op_id", length = 12)
    private String opId;

    @Column(length = 30)
    private String opttype;

    @Column(length = 16)
    private String oid;

    @Column(name = "op_content", length = 200)
    private String opContent;

    @Column(name = "opttime")
    private LocalDateTime opttime;
}