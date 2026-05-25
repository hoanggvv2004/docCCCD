package com.example.tkmau_service.controller;

import com.example.tkmau_service.dto.TemplateStatsResponse;
import com.example.tkmau_service.dto.TemplateTimeStatsResponse;
import com.example.tkmau_service.service.TemplateStatsService;
import com.example.tkmau_service.service.TemplateTimeStatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/template-stats")
public class TemplateStatsController {

    private final TemplateStatsService statsService;
    private final TemplateTimeStatsService timeStatsService;

    public TemplateStatsController(TemplateStatsService statsService,
            TemplateTimeStatsService timeStatsService) {
        this.statsService = statsService;
        this.timeStatsService = timeStatsService;
    }

    @GetMapping
    public TemplateStatsResponse summary() {
        return statsService.getStats();
    }

    @GetMapping("/time")
    public TemplateTimeStatsResponse timeStats(@RequestParam(defaultValue = "day") String period) {
        return timeStatsService.getStats(period);
    }
}
