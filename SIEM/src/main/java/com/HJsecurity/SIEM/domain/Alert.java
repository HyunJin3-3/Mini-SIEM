package com.HJsecurity.SIEM.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String attackType;
    private String sourceIp;
    private int count;
    @CreationTimestamp
    private LocalDateTime attackTime;
}
