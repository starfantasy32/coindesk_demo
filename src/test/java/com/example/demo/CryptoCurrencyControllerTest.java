package com.example.demo;

import com.example.demo.util.RestApiUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class CryptoCurrencyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCryptoCurrencyCrud() throws Exception {
        // --- 建立 JSON 字串新增 CryptoCurrency ---
        String cryptoJson = """
                {
                    "name": "Bitcoin1",
                    "disclaimer": "just for test",
                    "exchangeRateList": [
                        {
                            "currencyCode": "USD",
                            "currencySymbol": "$",
                            "rateStr": "57756.298",
                            "rate": 57756.2984,
                            "description": "United States Dollar"
                        },
                        {
                            "currencyCode": "EUR",
                            "currencySymbol": "€",
                            "rateStr": "52243.287",
                            "rate": 52243.2865,
                            "description": "Euro"
                        }
                    ]
                }
                """;

        // --- POST: 新增加密貨幣 ---
        String response = mockMvc.perform(post("/api/crypto/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cryptoJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bitcoin1"))
                .andReturn().getResponse().getContentAsString();

        System.out.println("CREATE Response: " + response);

        // --- GET: 取得所有加密貨幣 ---
        String allResponse = mockMvc.perform(get("/api/crypto"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        System.out.println("GET All Response: " + allResponse);

        // --- GET: 依名稱取得單一加密貨幣 ---
        String singleResponse = mockMvc.perform(get("/api/crypto/Bitcoin1"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        System.out.println("GET By Name Response: " + singleResponse);

        // --- PUT: 更新單一匯率 (USD) ---
        String updateJson = """
                {
                    "currencyCode": "USD",
                    "currencySymbol": "$",
                    "rateStr": "58000.000",
                    "rate": 58000.0,
                    "description": "United States Dollar Updated"
                }
                """;
        String updatedResponse = mockMvc.perform(put("/api/crypto/Bitcoin1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.exchangeRateList[?(@.currencyCode=='USD')].rateStr").value("58000.000"))
                .andReturn().getResponse().getContentAsString();
        System.out.println("PUT Update Response: " + updatedResponse);

        // --- DELETE: 刪除單一匯率 (EUR) ---
        String deleteCurrencyResponse = mockMvc.perform(delete("/api/crypto/Bitcoin1/EUR"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        System.out.println("DELETE EUR Response: " + deleteCurrencyResponse);

        // --- DELETE: 刪除整個 CryptoCurrency ---
        mockMvc.perform(delete("/api/crypto/Bitcoin1"))
                .andExpect(status().isOk());

        // --- GET: 確認刪除 ---
        mockMvc.perform(get("/api/crypto"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
    
    @Test
    void testGetCoindeskApi() {
        String url = "https://kengp3.github.io/blog/coindesk.json";

        // 直接呼叫工具類 GET 方法
        String response = RestApiUtil.get(url, String.class, null);

        System.out.println("Coindesk API Response:");
        System.out.println(response);
    }
    
    
}
