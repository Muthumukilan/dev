package com.trade.trade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockSoldResponse {
    private String stockCode;
    private String stockName;
    private String parentBrand;
    private double stockPrice;
    private String TradeStatus;
    private int stockQuantity;
}
