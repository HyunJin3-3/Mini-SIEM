package com.HJsecurity.SIEM.controller;

import com.HJsecurity.SIEM.domain.LogEvent;
import com.HJsecurity.SIEM.service.LogEventService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogEventController {

    private final LogEventService logEventService;

    public LogEventController(LogEventService logEventService) {
        this.logEventService = logEventService;
    }

    // 로그 저장
    @PostMapping
    public LogEvent saveLog(@RequestBody LogEvent logEvent) {
        return logEventService.saveLog(logEvent);
    }

    // 로그 조회
    @GetMapping
    public List<LogEvent> getAllLogs() {
        return logEventService.getAllLogs();
    }

    // IP로 특정 로그 조회
    @GetMapping("/ip/{ip}")
    public List<LogEvent> getLogsByIp(@PathVariable String ip){
        return logEventService.getLogsByIp(ip);
    }
}
