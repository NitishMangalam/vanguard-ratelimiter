package com.nitish.vanguard.controller;

import com.nitish.vanguard.annotation.RateLimited;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class GatekeeperController {

    @GetMapping("/secure-data")
    @RateLimited(capacity = 5, refillRate = 1) // Only 5 requests allowed!
    public Map<String, String> getSecureData() {
        return Map.of(
                "status", "Success",
                "message", "You have accessed the high-security data!",
                "thread", Thread.currentThread().toString() // This shows Virtual Thread info
        );
    }

    @GetMapping("/public-data")
    public String getPublicData() {
        return "This endpoint is NOT rate-limited. Feel free to refresh!";
    }
}