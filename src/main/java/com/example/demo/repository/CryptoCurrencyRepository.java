package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.CryptoCurrency;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@Repository
public interface CryptoCurrencyRepository extends JpaRepository<CryptoCurrency, String> {

    /**
     * 根據幣種名稱查詢
     * @param name 幣種名稱，例如 "Bitcoin"
     * @return 對應的 CryptoCurrency
     */
    CryptoCurrency findByName(String name);
    
}