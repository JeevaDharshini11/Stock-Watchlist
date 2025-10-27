package com.stockwatchlist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.stockwatchlist.repository.StockRepository;
import com.stockwatchlist.model.Stock;

@Controller
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockRepository stockRepo;

    @GetMapping
    public String listStocks(Model model) {
        model.addAttribute("stocks", stockRepo.findAll());
        return "stocks";
    }

    @PostMapping("/add")
    public String addStock(@RequestParam String symbol,
                           @RequestParam String companyName,
                           @RequestParam double currentPrice) {
        stockRepo.save(new Stock(null, symbol, companyName, currentPrice));
        return "redirect:/api/stocks";
    }
}
