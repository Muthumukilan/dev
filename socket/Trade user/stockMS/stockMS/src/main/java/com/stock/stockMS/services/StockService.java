package com.stock.stockMS.services;

import com.stock.stockMS.model.Stocks;
import com.stock.stockMS.repo.StocksRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class StockService {

    @Autowired
    private StocksRepo stocksRepo;

    private List<Stocks> stockData;

    @PostConstruct
    public void init() {

        this.stockData = stocksRepo.findAll();
        stockStreamService();
    }

    public double roundTwoDecimals(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public List<Stocks> stocksAfterRateChange(){
        List<Stocks> newStock = new ArrayList<>();
        List<Stocks> oldStocks = this.stockData;
        for(Stocks stock:oldStocks){
            Stocks s = stock;
            s.setStockPrice(roundTwoDecimals(priceChange(stock.getStockPrice(),stock.getRate())));
            newStock.add(s);
        }
        return newStock;
    }

    public double priceChange(double oldPrice,double rate){
        double newRate = ThreadLocalRandom.current().nextDouble((-1*rate),rate);
        System.out.println(newRate);
        double newPrice = oldPrice + (oldPrice * newRate/100);
        if(newPrice>0){
            return roundTwoDecimals(newPrice);
        }
        else
            return 0;
    }

    public Flux<List<Stocks>> stockStreamService() {
        return Flux.interval(Duration.ofSeconds(2))
                .map(i -> stocksAfterRateChange());
    }

}
