package com.HJsecurity.SIEM.controller;

import com.HJsecurity.SIEM.service.DetectionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/detect")
public class DetectionController {

    private final DetectionService detectionService;

    public DetectionController(DetectionService detectionService) {
        this.detectionService = detectionService;
    }

    @GetMapping("/bruteforce/{ip}")
    public String detect (@PathVariable String ip) {
        if (detectionService.detectBruteForce(ip)) {
            return "Brute Force Attack Detected";
        }
        else {
            return "No Attack";
        }
    }

}
