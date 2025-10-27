package com.stockwatchlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockwatchlist.model.Watchlist;

public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
}
