package com.user.user.controller;

import com.user.user.request.UserBuyStockRequest;
import com.user.user.request.UserSellStockRequest;
import com.user.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/buyStock/{id}")
    public ResponseEntity<Object> userBuyStock(@RequestBody UserBuyStockRequest userBuyStockRequest, @PathVariable int id){
        return userService.userBuy(userBuyStockRequest,id);
    }

    @PostMapping("sellStock")
    public ResponseEntity<Object> userSellStock(@RequestBody UserSellStockRequest userSellStockRequest){
        return userService.userSell(userSellStockRequest);
    }

    @GetMapping("seeProfit/{id}")
    public ResponseEntity<Object> userSeeProfit(@PathVariable int id){
        return userService.stockProfitLoss(id);
    }
}
