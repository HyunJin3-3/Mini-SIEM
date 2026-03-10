package com.HJsecurity.SIEM.service;

import com.HJsecurity.SIEM.domain.LogEvent;
import com.HJsecurity.SIEM.repository.LogEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetectionService {

    private final LogEventRepository logEventRepository;

    public DetectionService(LogEventRepository logEventRepository) {
        this.logEventRepository = logEventRepository;
    }

    // BruteForce 공격 탐지
    public boolean detectBruteForce(String ip) {

        int failCount = 0;

        List<LogEvent> logs = logEventRepository.findBySourceIp(ip);

        for (LogEvent log : logs) {
            if ("LOGIN_FAIL".equals(log.getEventType())) {
                failCount++;
            }
        }
        return failCount >= 5;
    }
}
