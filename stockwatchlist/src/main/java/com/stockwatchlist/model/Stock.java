package com.stockwatchlist.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbol;       // e.g. TCS, INFY
    private String companyName;  // e.g. Tata Consultancy Services
    private double currentPrice;
}
