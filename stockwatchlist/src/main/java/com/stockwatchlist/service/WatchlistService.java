package com.stockwatchlist.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.stockwatchlist.model.*;
import com.stockwatchlist.repository.*;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WatchlistService {

    private final WatchlistRepository watchlistRepo;
    private final UserRepository userRepo;
    private final StockRepository stockRepo;

    public Watchlist addToWatchlist(Long userId, Long stockId, double targetPrice, String note) {
        User user = userRepo.findById(userId).orElseThrow();
        Stock stock = stockRepo.findById(stockId).orElseThrow();

        Watchlist watchlist = new Watchlist();
        watchlist.setUser(user);
        watchlist.setStock(stock);
        watchlist.setTargetPrice(targetPrice);
        watchlist.setNote(note);

        return watchlistRepo.save(watchlist);
    }

    public List<Watchlist> getWatchlistByUser(Long userId) {
        return watchlistRepo.findAll()
                .stream()
                .filter(w -> w.getUser().getId().equals(userId))
                .toList();
    }
}
