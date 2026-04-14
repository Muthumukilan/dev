package com.trade.trade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@NoArgsConstructor
@AllArgsConstructor
@Data
public class StockResponse {
    private int id;
    private String stockCode;
    private String stockName;
    private String parentBrand;
    private double stockPrice;
    private double rate;
}
