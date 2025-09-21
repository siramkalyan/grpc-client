package com.siramkalyan.stock_client;

import com.siramkalyan.proto.StockRequest;
import com.siramkalyan.proto.StockResponse;
import com.siramkalyan.proto.StockTradingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StockGrpcClient {
    
    private final ManagedChannel channel;
    private final StockTradingServiceGrpc.StockTradingServiceBlockingStub blockingStub;
    
    public StockGrpcClient(@Value("${grpc.client.host:localhost}") String host,
                          @Value("${grpc.client.port:9090}") int port) {
        this.channel = ManagedChannelBuilder.forAddress(host, port)
                .usePlaintext()
                .build();
        this.blockingStub = StockTradingServiceGrpc.newBlockingStub(channel);
    }
    
    public StockResponse getStockPrice(String stockSymbol) {
        StockRequest request = StockRequest.newBuilder()
                .setStockSymbol(stockSymbol)
                .build();
        
        return blockingStub.getStockPrice(request);
    }
    
    public void shutdown() {
        channel.shutdown();
    }
}