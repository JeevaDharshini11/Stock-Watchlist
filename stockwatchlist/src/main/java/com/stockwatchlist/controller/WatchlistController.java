package com.stockwatchlist.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.stockwatchlist.service.WatchlistService;
import com.stockwatchlist.model.Watchlist;
import java.util.List;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor // Lombok auto-generates constructor
public class WatchlistController {

    private final WatchlistService service; // 'final' so Lombok injects it

    //  Add to watchlist
    @PostMapping("/add")
    public Watchlist addToWatchlist(@RequestParam Long userId,
                                    @RequestParam Long stockId,
                                    @RequestParam double targetPrice,
                                    @RequestParam String note) {
        return service.addToWatchlist(userId, stockId, targetPrice, note);
    }

    // Get watchlist for a user
    @GetMapping("/{userId}")
    public List<Watchlist> getUserWatchlist(@PathVariable Long userId) {
        return service.getWatchlistByUser(userId);
    }
}
