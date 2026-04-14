package com.trade.trade.request;

import com.trade.trade.response.StockData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserBuyStockRequest {
    private StockData stockData;
    private int quantity;
    private double currentPrice;
}
