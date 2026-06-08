package com.cryptolearn.controller;

import com.cryptolearn.service.CoinPriceService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/prices")
@CrossOrigin(origins = "http://localhost:5173")
public class CoinPriceController {

    private final CoinPriceService
            coinPriceService;

    public CoinPriceController(
            CoinPriceService coinPriceService
    ) {

        this.coinPriceService =
                coinPriceService;
    }

    @GetMapping
    public Map<String, Double>
    getAllPrices() {

        return coinPriceService
                .getAllPrices();
    }
}