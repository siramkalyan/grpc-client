package com.siramkalyan.stock_client;

import com.siramkalyan.proto.StockResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
public class StockController {
    
    @Autowired
    private StockGrpcClient stockGrpcClient;
    
    @GetMapping("/price/{symbol}")
    public StockPriceDto getStockPrice(@PathVariable String symbol) {
        StockResponse response = stockGrpcClient.getStockPrice(symbol);
        return new StockPriceDto(response.getStockSymbol(), response.getPrice(), response.getTimestamp());
    }
}