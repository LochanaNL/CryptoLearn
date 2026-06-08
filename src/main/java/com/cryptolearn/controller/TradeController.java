package com.cryptolearn.controller;

import com.cryptolearn.dto.BuyCoinRequestDTO;
import com.cryptolearn.dto.SellCoinRequestDTO;

import com.cryptolearn.service.TradeService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trade")
@CrossOrigin(origins = "http://localhost:5173")
public class TradeController {

    private final TradeService tradeService;

    public TradeController(
            TradeService tradeService) {

        this.tradeService = tradeService;
    }

    @PostMapping("/buy")
    public String buyCoin(
            @RequestBody BuyCoinRequestDTO request) {

        return tradeService.buyCoin(request);
    }

    @PostMapping("/sell")
    public String sellCoin(
        @RequestBody SellCoinRequestDTO request) {

        return tradeService.sellCoin(request);
    }
}