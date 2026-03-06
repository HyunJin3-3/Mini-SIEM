package com.HJsecurity.SIEM.service;

import com.HJsecurity.SIEM.domain.LogEvent;
import com.HJsecurity.SIEM.repository.LogEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class LogEventService {

    private final LogEventRepository logEventRepository;

    public LogEventService (LogEventRepository logEventRepository) {
        this.logEventRepository = logEventRepository;
    }

    // 로그 저장
    public LogEvent saveLog(LogEvent logEvent) {
        return logEventRepository.save(logEvent);
    }

    // 로그 조회
    public List<LogEvent> getAllLogs(){
        return logEventRepository.findAll();
    }

    // IP로 특정 로그 조회
    public List<LogEvent> getLogsByIp(String ip){
        return logEventRepository.findBySourceIp(ip);
    }
}