package com.HJsecurity.SIEM.repository;

import com.HJsecurity.SIEM.domain.LogEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogEventRepository extends JpaRepository<LogEvent, Long> {
}