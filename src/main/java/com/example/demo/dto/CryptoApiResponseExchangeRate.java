package com.example.demo.dto;

import java.math.BigDecimal;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
public class CryptoApiResponseExchangeRate {
	private String code;
	private String symbol;
	private String rate;
	private BigDecimal rate_float;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public BigDecimal getRate_float() {
		return rate_float;
	}

	public void setRate_float(BigDecimal rate_float) {
		this.rate_float = rate_float;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	private String description;
}
