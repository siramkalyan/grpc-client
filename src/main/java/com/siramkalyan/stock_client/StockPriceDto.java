package com.siramkalyan.stock_client;

public class StockPriceDto {
    private String stockSymbol;
    private double price;
    private String timestamp;
    
    public StockPriceDto(String stockSymbol, double price, String timestamp) {
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.timestamp = timestamp;
    }
    
    public String getStockSymbol() { return stockSymbol; }
    public double getPrice() { return price; }
    public String getTimestamp() { return timestamp; }
}