package com.trade.trade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockData {
    private String stockCode;
    private String stockName;
    private String parentBrand;
}
