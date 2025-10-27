package com.stockwatchlist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.stockwatchlist.repository.*;
import com.stockwatchlist.model.*;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final WatchlistRepository watchlistRepo;
    private final UserRepository userRepo;
    private final StockRepository stockRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("watchlists", watchlistRepo.findAll());
        model.addAttribute("stocks", stockRepo.findAll());
        model.addAttribute("users", userRepo.findAll());
        return "index"; // → refers to templates/index.html
    }


    @PostMapping("/add")
    public String addStock(@RequestParam Long userId,
                           @RequestParam Long stockId,
                           @RequestParam double targetPrice,
                           @RequestParam String note) {
        Watchlist w = new Watchlist();
        w.setUser(userRepo.findById(userId).orElseThrow());
        w.setStock(stockRepo.findById(stockId).orElseThrow());
        w.setTargetPrice(targetPrice);
        w.setNote(note);
        watchlistRepo.save(w);
        return "redirect:/";
    }
}
