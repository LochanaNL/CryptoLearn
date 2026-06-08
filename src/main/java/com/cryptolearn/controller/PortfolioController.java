package com.cryptolearn.controller;

import com.cryptolearn.entity.Portfolio;
import com.cryptolearn.dto.PortfolioSummaryDTO;
import com.cryptolearn.service.PortfolioService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins = "http://localhost:5173")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/{userId}")
    public Portfolio getPortfolio(@PathVariable Long userId) {
        return portfolioService.getPortfolio(userId);
    }

    @GetMapping("/summary/{userId}")
    public PortfolioSummaryDTO getSummary(@PathVariable Long userId) {
        return portfolioService.getPortfolioSummary(userId);
    }
}