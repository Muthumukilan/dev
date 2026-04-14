package com.trade.trade.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSellStockRequest {
    private int stockBoughtId;
    private double currentStockPrice;
}
