package com.tenpo.sincrono.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "call_history")
@Data
public class CallHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime timestamp;
    private String endpoint;
    @Column(columnDefinition = "text")
    private String parameters;
    @Column(columnDefinition = "text")
    private String response;
    private boolean error;

}
