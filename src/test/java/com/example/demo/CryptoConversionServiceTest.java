package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.example.demo.Adapter.OffsetDateTimeAdapter;
import com.example.demo.dto.CryptoApiResponse;
import com.example.demo.model.CryptoCurrency;
import com.example.demo.model.ExchangeRate;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class CryptoConversionServiceTest {
	String mockDate = "{\"time\":{\"updated\":\"Sep 2, 2024 07:07:20 UTC\",\"updatedISO\":\"2024-09-02T07:07:20+00:00\",\"updateduk\":\"Sep 2, 2024 at 08:07 BST\"},\"disclaimer\":\"just for test\",\"chartName\":\"Bitcoin\",\"bpi\":{\"USD\":{\"code\":\"USD\",\"symbol\":\"$\",\"rate\":\"57,756.298\",\"description\":\"United States Dollar\",\"rate_float\":57756.2984},\"GBP\":{\"code\":\"GBP\",\"symbol\":\"£\",\"rate\":\"43,984.02\",\"description\":\"British Pound Sterling\",\"rate_float\":43984.0203},\"EUR\":{\"code\":\"EUR\",\"symbol\":\"€\",\"rate\":\"52,243.287\",\"description\":\"Euro\",\"rate_float\":52243.2865}}}";

	Gson gson = new GsonBuilder().registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeAdapter()).create();
	
	
	/**
	 * 針對資料轉換相關邏輯作單元測試。
	 */
	@Test
	public void testChangeByCryptoApiResponse() {
		CryptoApiResponse cryptoApiResponse = gson.fromJson(mockDate, CryptoApiResponse.class);
		CryptoCurrency cryptoCurrency = new CryptoCurrency();
		cryptoCurrency.changeByCryptoApiResponse(cryptoApiResponse);
		assertEquals(3, cryptoCurrency.getExchangeRateList().size());
		assertEquals("just for test", cryptoCurrency.getDisclaimer());
		assertEquals("Bitcoin", cryptoCurrency.getName());
		List<ExchangeRate> exchangeRate = cryptoCurrency.getExchangeRateList();

		assertEquals("USD", exchangeRate.get(0).getCurrencyCode());
		assertEquals("$", exchangeRate.get(0).getCurrencySymbol());
		assertEquals("57,756.298", exchangeRate.get(0).getRateStr());
		assertEquals("United States Dollar", exchangeRate.get(0).getDescription());
		BigDecimal expected = new BigDecimal("57756.2984");
		assertEquals(expected, exchangeRate.get(0).getRateFloat());

		assertEquals("GBP", exchangeRate.get(1).getCurrencyCode());
		assertEquals("£", exchangeRate.get(1).getCurrencySymbol());
		assertEquals("43,984.02", exchangeRate.get(1).getRateStr());
		assertEquals("British Pound Sterling", exchangeRate.get(1).getDescription());
		expected = new BigDecimal("43984.0203");
		assertEquals(expected, exchangeRate.get(1).getRateFloat());

		assertEquals("EUR", exchangeRate.get(2).getCurrencyCode());
		assertEquals("€", exchangeRate.get(2).getCurrencySymbol());
		assertEquals("52,243.287", exchangeRate.get(2).getRateStr());
		assertEquals("Euro", exchangeRate.get(2).getDescription());
		expected = new BigDecimal("52243.2865");
		assertEquals(expected, exchangeRate.get(2).getRateFloat());
	}
	/**
	 * 測試呼叫資料轉換的 API,並顯示其內容。
	 */
	@Test
	public void testChangeByCryptoApiResponseShow() {
		CryptoApiResponse cryptoApiResponse = gson.fromJson(mockDate, CryptoApiResponse.class);
		CryptoCurrency cryptoCurrency = new CryptoCurrency();
		cryptoCurrency.changeByCryptoApiResponse(cryptoApiResponse);
		System.out.println(gson.toJson(cryptoCurrency));
	}
	
	
	
	

}
