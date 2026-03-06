package com.HJsecurity.SIEM.repository;

import com.HJsecurity.SIEM.domain.LogEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogEventRepository extends JpaRepository<LogEvent, Long> {

    // IP로 특정 로그 조회
    List<LogEvent> findBySourceIp(String sourceIp);
}