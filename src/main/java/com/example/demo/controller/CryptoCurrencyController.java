package com.example.demo.controller;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Adapter.OffsetDateTimeAdapter;
import com.example.demo.model.CryptoCurrency;
import com.example.demo.model.ExchangeRate;
import com.example.demo.service.CryptoCurrencyService;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@RestController
@RequestMapping("/api/crypto")
public class CryptoCurrencyController {
	Gson gson = new GsonBuilder().registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeAdapter()).create();

	@Autowired
	CryptoCurrencyService cryptoCurrencyService;

	/**
	 * 取得所有加密貨幣資料 URL: GET /api/crypto
	 * 
	 * @return 所有 CryptoCurrency 列表
	 */
	@GetMapping
	public List<CryptoCurrency> getAll() {
		return cryptoCurrencyService.findAll();
	}

	/**
	 * 依名稱取得單一加密貨幣 URL: GET /api/crypto/{name}
	 * 
	 * @param name 加密貨幣名稱
	 * @return CryptoCurrency 物件
	 */
	@GetMapping("/{name}")
	public CryptoCurrency getByName(@PathVariable String name) {
		return cryptoCurrencyService.findByName(name);
	}

	/**
	 * 依加密貨幣名稱與幣別代碼取得單一匯率 URL: GET /api/crypto/{name}/{currencyCode}
	 * 
	 * @param name         加密貨幣名稱
	 * @param currencyCode 幣別代碼 (USD, EUR, GBP...)
	 * @return 對應的 ExchangeRate，找不到回傳 null
	 */
	@GetMapping("/{name}/{currencyCode}")
	public ExchangeRate getByName(@PathVariable String name, @PathVariable String currencyCode) {
		CryptoCurrency cryptoCurrency = cryptoCurrencyService.findByName(name);
		ExchangeRate rate = cryptoCurrency.getExchangeRateList().stream()//
				.filter(x -> x.getCurrencyCode().equals(currencyCode))//
				.findFirst()//
				.orElse(null);
		return rate;
	}

	/**
	 * 更新指定加密貨幣的單一匯率 URL: PUT /api/crypto/{name}
	 * 
	 * @param name         加密貨幣名稱
	 * @param exchangeRate 要更新的匯率資料
	 * @return 更新後的 CryptoCurrency
	 */
	@PutMapping("/{name}")
	public CryptoCurrency update(@PathVariable String name, @RequestBody ExchangeRate exchangeRate) {
		CryptoCurrency crypto = cryptoCurrencyService.findByName(name);
		if (crypto == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "幣別不存在，非法交易");
		}
		crypto.timeUpdate();
		crypto.changeByExchangeRate(exchangeRate);
		return cryptoCurrencyService.saveOrUpdate(crypto);
	}

	/**
	 * 新增加密貨幣 URL: POST /api/crypto/create
	 * 
	 * @param response JSON 字串格式的 CryptoCurrency
	 * @return 新增後的 CryptoCurrency
	 */
	@PostMapping("/create")
	public CryptoCurrency create(@RequestBody String response) {
		CryptoCurrency cryptoCurrency = gson.fromJson(response, CryptoCurrency.class);
		if (cryptoCurrencyService.findByName(cryptoCurrency.getName()) != null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "幣別已存在，非法交易");
		}
		cryptoCurrency.timeUpdate();
		for (ExchangeRate exchangeRate : cryptoCurrency.getExchangeRateList()) {
			exchangeRate.setCrypto(cryptoCurrency);
		}
		return cryptoCurrencyService.saveOrUpdate(cryptoCurrency);
	}

	/**
	 * 刪除整個加密貨幣 URL: DELETE /api/crypto/{name}
	 * 
	 * @param name 加密貨幣名稱
	 */
	@DeleteMapping("/{name}")
	public void deleteCryptoCurrency(@PathVariable String name) {
		CryptoCurrency crypto = cryptoCurrencyService.findByName(name);
		if (crypto == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "幣別不存在，非法交易");
		}
		cryptoCurrencyService.delete(crypto);
	}

	/**
	 * 刪除加密貨幣的單一匯率 URL: DELETE /api/crypto/{name}/{currencyCode}
	 * 
	 * @param name         加密貨幣名稱
	 * @param currencyCode 幣別代碼
	 * @return 刪除指定匯率後的 CryptoCurrency
	 */
	@DeleteMapping("/{name}/{currencyCode}")
	public CryptoCurrency deleteCurrencyCode(@PathVariable String name, @PathVariable String currencyCode) {
		CryptoCurrency crypto = cryptoCurrencyService.findByName(name);
		if (crypto == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "幣別不存在，非法交易");
		}
		List<ExchangeRate> rates = crypto.getExchangeRateList().stream()
				.filter(x -> !x.getCurrencyCode().equals(currencyCode)).toList();
		crypto.setExchangeRateList(rates);
		return crypto;
	}

}
