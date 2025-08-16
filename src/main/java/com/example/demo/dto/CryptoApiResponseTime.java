package com.example.demo.dto;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import com.google.gson.annotations.SerializedName;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
public class CryptoApiResponseTime {
	private String updated;
	@SerializedName("updatedISO")
	private String updatedIso;
	private String updateduk;

	public String getUpdated() {
		return updated;
	}

	public void setUpdated(String updated) {
		this.updated = updated;
	}

	public String getUpdatedIso() {
		return updatedIso;
	}

	public void setUpdatedIso(String updatedIso) {
		this.updatedIso = updatedIso;
	}

	public String getUpdateduk() {
		return updateduk;
	}

	public void setUpdateduk(String updateduk) {
		this.updateduk = updateduk;
	}

	public OffsetDateTime getOffsetDateTime() {
		if (updatedIso == null || updatedIso.isEmpty()) {
			return null;
		}
		return OffsetDateTime.parse(updatedIso, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}

}
