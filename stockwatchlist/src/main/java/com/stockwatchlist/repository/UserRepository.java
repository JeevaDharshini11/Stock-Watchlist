package com.stockwatchlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockwatchlist.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
