package com.trade.trade.controller;

import com.trade.trade.config.client.RSocketClient;
import com.trade.trade.request.UserBuyStockRequest;
import com.trade.trade.request.UserSellStockRequest;
import com.trade.trade.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class StockController {
    @Autowired
    private RSocketClient rSocketClient;

    @Autowired
    private TradeService tradeService;

    @GetMapping("get/stock")
    public String getStock(){
        rSocketClient.getStockData();
        return "get stocks";
    }

    @PostMapping("/buyStock/{id}")
    public ResponseEntity<Object> userBuyStock(@RequestBody UserBuyStockRequest userBuyStockRequest, @PathVariable int id){
        return tradeService.userBuy(userBuyStockRequest,id);
    }

    @PostMapping("sellStock")
    public ResponseEntity<Object> userSellStock(@RequestBody UserSellStockRequest userSellStockRequest){
        return tradeService.userSell(userSellStockRequest);
    }

    @GetMapping("seeProfit/{id}")
    public ResponseEntity<Object> userSeeProfit(@PathVariable int id){
        return tradeService.stockProfitLoss(id);
    }
}
