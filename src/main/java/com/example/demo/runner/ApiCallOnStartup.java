package com.example.demo.runner;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.example.demo.dto.CryptoApiResponse;
import com.example.demo.model.CryptoCurrency;
import com.example.demo.repository.CryptoCurrencyRepository;
import com.example.demo.util.RestApiUtil;
import com.google.gson.Gson;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@Component
public class ApiCallOnStartup {

	Gson gson = new Gson();

	@Autowired
	CryptoCurrencyRepository repository;

	@EventListener(ApplicationReadyEvent.class)
	public void callApi() {
		String url = "https://kengp3.github.io/blog/coindesk.json";

		Map<String, String> headers = new HashMap<>();
		headers.put("Accept", "application/json");

		String response = RestApiUtil.get(url, String.class, headers);

		CryptoApiResponse cryptoApiResponse = gson.fromJson(response, CryptoApiResponse.class);
		CryptoCurrency cryptoCurrency = repository.findByName(cryptoApiResponse.getChartName());
		if (null == cryptoCurrency) {
			cryptoCurrency = new CryptoCurrency();
		}
		cryptoCurrency.changeByCryptoApiResponse(cryptoApiResponse);
		repository.save(cryptoCurrency);

	}
}
