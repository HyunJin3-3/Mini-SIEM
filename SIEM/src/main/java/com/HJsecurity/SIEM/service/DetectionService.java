package com.HJsecurity.SIEM.service;

import com.HJsecurity.SIEM.domain.Alert;
import com.HJsecurity.SIEM.domain.LogEvent;
import com.HJsecurity.SIEM.repository.AlertRepository;
import com.HJsecurity.SIEM.repository.LogEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetectionService {

    private final LogEventRepository logEventRepository;
    private final AlertRepository alertRepository;

    public DetectionService(LogEventRepository logEventRepository, AlertRepository alertRepository) {
        this.logEventRepository = logEventRepository;
        this.alertRepository = alertRepository;
    }

    // BruteForce 공격 탐지
    public Alert detectBruteForce(String ip) {

        int failCount = 0;

        List<LogEvent> logs = logEventRepository.findBySourceIp(ip);

        for (LogEvent log : logs) {
            if ("LOGIN_FAIL".equals(log.getEventType())) {
                failCount++;
            }
        }

        if (failCount >= 5) {
            Alert alert = new Alert();
            alert.setSourceIp(ip);
            alert.setAttackType("BrutForce-Attack");
            return alertRepository.save(alert);
        }

        return null;
    }
}
