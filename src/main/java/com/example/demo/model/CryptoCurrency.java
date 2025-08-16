package com.example.demo.model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.beans.BeanUtils;

import com.example.demo.dto.CryptoApiResponse;
import com.example.demo.dto.CryptoApiResponseExchangeRate;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * 加密貨幣種類
 * 
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@Entity
@Table(name = "crypto_currency")
public class CryptoCurrency {

	@Id
	private String name;
	/** 更新時間，使用 ISO 標準格式 */
	private OffsetDateTime updated;
	/**
	 * 免責聲明
	 */
	private String disclaimer;

	@OneToMany(mappedBy = "crypto", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<ExchangeRate> exchangeRateList;

	/**
	 * 依照CryptoApiResponse做資料修改
	 */
	public void changeByCryptoApiResponse(CryptoApiResponse cryptoApiResponse) {
		this.name = cryptoApiResponse.getChartName();
		this.disclaimer = cryptoApiResponse.getDisclaimer();
		this.updated = cryptoApiResponse.getTime().getOffsetDateTime();

		Map<String, CryptoApiResponseExchangeRate> map = cryptoApiResponse.getBpi();
		if (null == exchangeRateList) {
			exchangeRateList = new ArrayList<ExchangeRate>();
		}
		for (Entry<String, CryptoApiResponseExchangeRate> entry : map.entrySet()) {
			ExchangeRate rate = exchangeRateList.stream()//
					.filter(x -> entry.getKey().equals(x.getCurrencyCode()))//
					.findFirst()//
					.orElseGet(() -> {
						ExchangeRate exchangeRate = new ExchangeRate();
						exchangeRateList.add(exchangeRate);
						return exchangeRate;
					});
			rate.setCryptoApiResponseExchangeRate(entry.getValue());
			rate.setCrypto(this);
		}

	}

	/***
	 * 更新匯率資料
	 * 
	 * @param exchangeRate
	 */
	public void changeByExchangeRate(ExchangeRate exchangeRate) {
		ExchangeRate rate = exchangeRateList.stream()//
				.filter(x -> exchangeRate.getCurrencyCode().equals(x.getCurrencyCode()))//
				.findFirst()//
				.orElseGet(() -> {
					exchangeRateList.add(exchangeRate);
					return exchangeRate;
				});
		exchangeRate.setCrypto(this);
		BeanUtils.copyProperties(exchangeRate, rate, "id", "crypto");
	}

	/**
	 * 更新時間戳
	 */
	public void timeUpdate() {
		this.updated = OffsetDateTime.now();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<ExchangeRate> getExchangeRateList() {
		return exchangeRateList;
	}

	public void setExchangeRateList(List<ExchangeRate> exchangeRateList) {
		this.exchangeRateList = exchangeRateList;
	}

	public OffsetDateTime getUpdated() {
		return updated;
	}

	public void setUpdated(OffsetDateTime updated) {
		this.updated = updated;
	}

	public String getDisclaimer() {
		return disclaimer;
	}

	public void setDisclaimer(String disclaimer) {
		this.disclaimer = disclaimer;
	}

}
