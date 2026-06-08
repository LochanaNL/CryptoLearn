package com.cryptolearn.controller;

import com.cryptolearn.entity.Watchlist;
import com.cryptolearn.service.WatchlistService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/watchlist")
@CrossOrigin(origins = "http://localhost:5173")
public class WatchlistController {

    private final WatchlistService watchlistService;

    public WatchlistController(
            WatchlistService watchlistService) {

        this.watchlistService = watchlistService;
    }

    @PostMapping
    public Watchlist addToWatchlist(
            @RequestBody Watchlist watchlist) {

        return watchlistService.addToWatchlist(watchlist);
    }

    @GetMapping("/{userId}")
    public List<Watchlist> getUserWatchlist(
            @PathVariable Long userId) {

        return watchlistService.getUserWatchlist(userId);
    }
}