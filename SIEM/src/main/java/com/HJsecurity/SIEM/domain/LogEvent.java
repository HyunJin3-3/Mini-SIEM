package com.HJsecurity.SIEM.domain;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
public class LogEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sourceIp;
    private String eventType;
    private String message;
    @CreationTimestamp
    private LocalDateTime eventTime;
}
