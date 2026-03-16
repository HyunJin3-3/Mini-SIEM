package com.HJsecurity.SIEM.service;

import com.HJsecurity.SIEM.domain.Alert;
import com.HJsecurity.SIEM.domain.LogEvent;
import com.HJsecurity.SIEM.repository.AlertRepository;
import com.HJsecurity.SIEM.repository.LogEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.handler.BeanNameUrlHandlerMapping;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DetectionService {

    private final LogEventRepository logEventRepository;
    private final AlertRepository alertRepository;
    private final BeanNameUrlHandlerMapping beanNameUrlHandlerMapping;

    private String bruteForce_A = "BruteForce-Attack";

    public DetectionService(LogEventRepository logEventRepository, AlertRepository alertRepository, BeanNameUrlHandlerMapping beanNameUrlHandlerMapping) {
        this.logEventRepository = logEventRepository;
        this.alertRepository = alertRepository;
        this.beanNameUrlHandlerMapping = beanNameUrlHandlerMapping;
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

        // 실패횟수가 5회 이상이면서, Alert에 등록되지 않은 공격이면 Alert 테이블이 데이터를 등록한다.
        if (failCount >= 5) {

            Optional<Alert> brAlert = alertRepository.findBySourceIpAndAttackTypeOrderByAttackTime(ip, bruteForce_A);
            // Alert 테이블에 값이 있는지 확인
            if (brAlert.isPresent()) {
                Alert alert_brAlert = brAlert.get();
                LocalDateTime alertCreateTime = alert_brAlert.getAttackTime();
                // Alert 테이블에 5분 이내로 기록이 존재하면 기존에 등록된 Alert 데이터 값을 반환한다.
                if (alertCreateTime.isAfter(LocalDateTime.now().minusMinutes(5))) {
                    return alert_brAlert;
                }
            }
            Alert alert = new Alert();
            alert.setSourceIp(ip);
            alert.setAttackType(bruteForce_A);
            return alertRepository.save(alert);
        }
        return null;
    }
}