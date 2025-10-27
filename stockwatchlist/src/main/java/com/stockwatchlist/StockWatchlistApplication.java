package com.stockwatchlist;

import com.stockwatchlist.model.Stock;
import com.stockwatchlist.model.User;
import com.stockwatchlist.repository.StockRepository;
import com.stockwatchlist.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StockWatchlistApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockWatchlistApplication.class, args);
	}
    @Bean
    CommandLineRunner initData(UserRepository userRepo, StockRepository stockRepo) {
        return args -> {
            if (userRepo.count() == 0) {
                userRepo.save(new User(null, "Alice", "alice@mail.com", "pass"));
                userRepo.save(new User(null, "Jeeva", "jeeva@mail.com", "12345"));
            }

            if (stockRepo.count() == 0) {
                stockRepo.save(new Stock(null, "TCS", "Tata Consultancy Services", 3750.0));
                stockRepo.save(new Stock(null, "INFY", "Infosys Ltd", 1420.0));
            }
        };
    }

}

