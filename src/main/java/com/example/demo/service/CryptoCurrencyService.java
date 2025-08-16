package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.CryptoCurrency;
import com.example.demo.repository.CryptoCurrencyRepository;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@Service
public class CryptoCurrencyService {
	@Autowired
	CryptoCurrencyRepository cryptoCurrencyRepository;

	// CREATE 、 UPDATE
	public CryptoCurrency saveOrUpdate(CryptoCurrency crypto) {
		return cryptoCurrencyRepository.save(crypto);
	}

	// READ
	public List<CryptoCurrency> findAll() {
		return cryptoCurrencyRepository.findAll();
	}

	public CryptoCurrency findByName(String name) {
		return cryptoCurrencyRepository.findByName(name);
	}

	// DELETE
	public void delete(CryptoCurrency cryptoCurrency) {
		cryptoCurrencyRepository.delete(cryptoCurrency);
	}
}
