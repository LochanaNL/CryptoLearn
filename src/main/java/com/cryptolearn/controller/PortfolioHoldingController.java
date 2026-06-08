package com.cryptolearn.controller;

import com.cryptolearn.dto.PortfolioHoldingRequestDTO;
import com.cryptolearn.entity.PortfolioHolding;
import com.cryptolearn.service.PortfolioHoldingService;
import com.cryptolearn.dto.HoldingSummaryDTO;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/holdings")
@CrossOrigin(origins = "http://localhost:5173")
public class PortfolioHoldingController {

    private final PortfolioHoldingService portfolioHoldingService;

    public PortfolioHoldingController(
            PortfolioHoldingService portfolioHoldingService) {

        this.portfolioHoldingService =
                portfolioHoldingService;
    }

    @PostMapping
    public PortfolioHolding addHolding(
            @RequestBody PortfolioHoldingRequestDTO request) {

        return portfolioHoldingService
                .addHolding(request);
    }

    @GetMapping("/{userId}")
    public List<PortfolioHolding>
    getUserHoldings(
            @PathVariable Long userId) {

        return portfolioHoldingService
                .getUserHoldings(userId);
    }

    @GetMapping("/summary/{userId}")
    public List<HoldingSummaryDTO>
    getHoldingSummary(
            @PathVariable Long userId) {

        return portfolioHoldingService
                .getHoldingSummary(userId);
    }
}