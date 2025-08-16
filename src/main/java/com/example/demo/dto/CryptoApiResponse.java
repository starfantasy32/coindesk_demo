package com.example.demo.dto;

import java.util.Map;

/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
public class CryptoApiResponse {
	private CryptoApiResponseTime time;
	private String disclaimer;
	private String chartName;
	private Map<String, CryptoApiResponseExchangeRate> bpi;


	
	
	public CryptoApiResponseTime getTime() {
		return time;
	}

	public void setTime(CryptoApiResponseTime time) {
		this.time = time;
	}

	public String getDisclaimer() {
		return disclaimer;
	}

	public void setDisclaimer(String disclaimer) {
		this.disclaimer = disclaimer;
	}

	public String getChartName() {
		return chartName;
	}

	public void setChartName(String chartName) {
		this.chartName = chartName;
	}

	public Map<String, CryptoApiResponseExchangeRate> getBpi() {
		return bpi;
	}

	public void setBpi(Map<String, CryptoApiResponseExchangeRate> bpi) {
		this.bpi = bpi;
	}
}
