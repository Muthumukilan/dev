package com.trade.trade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockBoughtResponse {
    private int boughtId;
    private StockData stockData;
    private double stockPrice;
    private String TradeStatus;
    private int stockQuantity;
}
