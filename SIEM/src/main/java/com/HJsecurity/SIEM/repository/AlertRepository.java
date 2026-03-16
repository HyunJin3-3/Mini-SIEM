package com.HJsecurity.SIEM.repository;

import com.HJsecurity.SIEM.domain.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    // 공격 타입이 같은 Alert 있는지 Time 기준으로 조회
    Optional<Alert> findBySourceIpAndAttackTypeOrderByAttackTime(String sourceIp, String attackType);
}
