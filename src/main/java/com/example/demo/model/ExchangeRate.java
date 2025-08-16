package com.example.demo.model;

import java.math.BigDecimal;

import com.example.demo.dto.CryptoApiResponseExchangeRate;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
@Entity
@Table(name = "exchange_rate")
public class ExchangeRate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonIgnore
	private transient Long id;

	/**
	 * 幣別代碼，"USD", "EUR", "GBP"
	 */
	private String currencyCode;

	/**
	 * 幣別符號，"$", "€", "£"
	 */
	private String currencySymbol;

	/**
	 * 帶千分位的字串價格
	 */
	private String rateStr;

	/**
	 * 用於計算或數值比較
	 */
	@Column(name = "rate_float", precision = 19, scale = 8)
	private BigDecimal rateFloat;

	/**
	 * 幣別描述
	 */
	private String description;

	@ManyToOne
	@JoinColumn(name = "crypto_name")
	@JsonBackReference
	@JsonIgnore
	private transient CryptoCurrency crypto;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCurrencySymbol() {
		return currencySymbol;
	}

	public void setCurrencySymbol(String currencySymbol) {
		this.currencySymbol = currencySymbol;
	}

	public String getRateStr() {
		return rateStr;
	}

	public BigDecimal getRateFloat() {
		return rateFloat;
	}

	public void setRateFloat(BigDecimal rateFloat) {
		this.rateFloat = rateFloat;
	}

	public void setRateStr(String rateStr) {
		this.rateStr = rateStr;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CryptoCurrency getCrypto() {
		return crypto;
	}

	public void setCrypto(CryptoCurrency crypto) {
		this.crypto = crypto;
	}

	public void setCryptoApiResponseExchangeRate(CryptoApiResponseExchangeRate value) {
		this.currencyCode = value.getCode();
		this.currencySymbol = value.getSymbol();
		this.description = value.getDescription();
		this.rateStr = value.getRate();
		this.rateFloat = value.getRate_float();

	}

}