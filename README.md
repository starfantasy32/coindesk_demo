# Coindesk Demo - 虛擬貨幣 CRUD 專案

## 專案簡介
這是一個簡單的虛擬貨幣 CRUD 專案，使用 **Spring Boot** 與 **H2 資料庫** 實作。  
專案啟動時，Spring Data JPA 會自動建置資料庫表格，並提供 RESTful API 供管理與查詢虛擬貨幣及匯率。

---

## 技術堆疊
- Java 17+
- Spring Boot
- Spring Data JPA
- H2 Database (in-memory)
- Gson (JSON 解析)
- Maven

## Postman 測試

Postman 測試檔位於：

src/main/resources/postman/coindesk_demo.postman_collection.json

可直接匯入 Postman 執行測試。
