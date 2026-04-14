package com.trade.trade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockProfitLossResponse {
    private StockSoldResponse stockSoldResponse;
    private double profitLoss;
}
