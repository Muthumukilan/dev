package com.trade.trade.service;

import com.trade.trade.request.UserBuyStockRequest;
import com.trade.trade.request.UserSellStockRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TradeService {

    private RestTemplate restTemplate;

    TradeService(){
        this.restTemplate = new RestTemplate();
    }


    public ResponseEntity<Object> userBuy(UserBuyStockRequest userBuyStockRequest, int id) {
        String url = "http://localhost:8082/buyStock/" + id;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<UserBuyStockRequest> request = new HttpEntity<>(userBuyStockRequest, headers);
        return restTemplate.exchange(url, HttpMethod.POST, request, Object.class);
    }

    public ResponseEntity<Object> userSell(UserSellStockRequest userSellStockRequest) {
        String url = "http://localhost:8082/sellStock";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<UserSellStockRequest> request = new HttpEntity<>(userSellStockRequest, headers);
        return restTemplate.exchange(url, HttpMethod.POST, request, Object.class);
    }

    public ResponseEntity<Object> stockProfitLoss(int id) {
        String url = "http://localhost:8082/seeProfit/" + id;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<?> request = new HttpEntity<>(headers);
        return restTemplate.exchange(url, HttpMethod.GET, request, Object.class);
    }
}
