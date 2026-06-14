package com.nitish.vanguard.repository;

import com.nitish.vanguard.model.RateLimitLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RateLimitLogRepository extends JpaRepository<RateLimitLog,Long> {
}
