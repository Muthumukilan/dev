package com.stock.stockMS.controller;

import com.stock.stockMS.model.Stocks;
import com.stock.stockMS.services.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.util.List;

@Controller
public class StockController {

    @Autowired
    private StockService stockService;

    @MessageMapping("stock.data")
    public Flux<List<Stocks>> getStocksData(){
        return stockService.stockStreamService();
    }

}
