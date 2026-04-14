package com.user.user.service;

import com.user.user.enums.TradeEnum;
import com.user.user.model.ProfitLoss;
import com.user.user.model.UserAccount;
import com.user.user.model.UserTradeDetails;
import com.user.user.repo.ProfitLossRepo;
import com.user.user.repo.UserAccountRepo;
import com.user.user.repo.UserTradeDetailsRepo;
import com.user.user.request.UserBuyStockRequest;
import com.user.user.request.UserSellStockRequest;
import com.user.user.response.StockBoughtResponse;
import com.user.user.response.StockProfitLossResponse;
import com.user.user.response.StockSoldResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private ProfitLossRepo profitLossRepo;
    @Autowired
    private UserAccountRepo userAccountRepo;
    @Autowired
    private UserTradeDetailsRepo userTradeDetailsRepo;

    public ResponseEntity<Object> userBuy(UserBuyStockRequest userBuyStockRequest, int userId){
        UserAccount user = userAccountRepo.findById(userId).orElse(null);
        if(null != user){
            if(user.getAmount()>=(userBuyStockRequest.getCurrentPrice()*userBuyStockRequest.getQuantity())){
                UserTradeDetails userTradeDetails = new UserTradeDetails();
                userTradeDetails.setUserAccount(user);
                userTradeDetails.setTradeStatus(String.valueOf(TradeEnum.BOUGHT));
                userTradeDetails.setSold(false);
                userTradeDetails.setStockCode(userBuyStockRequest.getStockData().getStockCode());
                userTradeDetails.setStockName(userBuyStockRequest.getStockData().getStockName());
                userTradeDetails.setParentBrand(userBuyStockRequest.getStockData().getParentBrand());
                userTradeDetails.setStockBoughtPrice(userBuyStockRequest.getCurrentPrice());
                userTradeDetails.setStockSoldPrice(0);
                userTradeDetails.setStockQuantity(userBuyStockRequest.getQuantity());
                UserTradeDetails userTradeDetails1 = userTradeDetailsRepo.save(userTradeDetails);

                user.setAmount(user.getAmount()-(userBuyStockRequest.getCurrentPrice()*userBuyStockRequest.getQuantity()));
                userAccountRepo.save(user);

                StockBoughtResponse stockBoughtResponse = new StockBoughtResponse(
                        userTradeDetails1.getId(),
                        userBuyStockRequest.getStockData(),
                        userTradeDetails1.getStockBoughtPrice(),
                        userTradeDetails1.getTradeStatus(),
                        userTradeDetails1.getStockQuantity()
                );
                return ResponseEntity.ok(stockBoughtResponse);
            }
        }
        return ResponseEntity.ok().build();
    }

    public ResponseEntity<Object> userSell(UserSellStockRequest userSellStockRequest){
        UserTradeDetails userTradeDetails = userTradeDetailsRepo.findById(userSellStockRequest.getStockBoughtId()).orElse(null);
        if(null!=userTradeDetails && !userTradeDetails.isSold()){
            UserTradeDetails newUserTradeDetails = new UserTradeDetails();
            userTradeDetails.setSold(true);
            userTradeDetails.setStockSoldPrice(userSellStockRequest.getCurrentStockPrice());
            userTradeDetails.setTradeStatus(String.valueOf(TradeEnum.SOLD));
            userTradeDetailsRepo.save(userTradeDetails);

            double profitLose = (userTradeDetails.getStockSoldPrice() - userTradeDetails.getStockBoughtPrice())*userTradeDetails.getStockQuantity();
            
            UserAccount userAccount = userTradeDetails.getUserAccount();
            ProfitLoss profitLoss = new ProfitLoss();
            profitLoss.setProfitLose(profitLose);
            profitLoss.setUserAccount(userAccount);
            profitLoss.setUserTradeDetails(userTradeDetails);
            
            profitLossRepo.save(profitLoss);

            StockSoldResponse stockSoldResponse = new StockSoldResponse(
                    userTradeDetails.getStockCode(),
                    userTradeDetails.getStockName(),
                    userTradeDetails.getParentBrand(),
                    userTradeDetails.getStockBoughtPrice(),
                    userTradeDetails.getTradeStatus(),
                    userTradeDetails.getStockQuantity()
            );

//            StockProfitLossResponse stockProfitLossResponse = getStockProfitLossResponse(userTradeDetails, profitLose);
            return ResponseEntity.ok(stockSoldResponse);
        }
        return ResponseEntity.badRequest().build();
    }

    private static StockProfitLossResponse getStockProfitLossResponse(UserTradeDetails userTradeDetails, double profitLose) {
        StockSoldResponse stockSoldResponse = new StockSoldResponse(
                userTradeDetails.getStockCode(),
                userTradeDetails.getStockName(),
                userTradeDetails.getParentBrand(),
                userTradeDetails.getStockBoughtPrice(),
                userTradeDetails.getTradeStatus(),
                userTradeDetails.getStockQuantity()
        );
        StockProfitLossResponse stockProfitLossResponse = new StockProfitLossResponse(
                stockSoldResponse,
                profitLose
        );
        return stockProfitLossResponse;
    }

    public ResponseEntity<Object> stockProfitLoss(int id){
        List<ProfitLoss> profitLosses = profitLossRepo.findAllById(id).orElse(null);
        List<StockProfitLossResponse> stockProfitLossResponses = new ArrayList<>();
        if(null != profitLosses){
            for (ProfitLoss p:profitLosses){
                StockProfitLossResponse stockProfitLossResponse = getStockProfitLossResponse(p.getUserTradeDetails(), p.getProfitLose());
                stockProfitLossResponses.add(stockProfitLossResponse);
            }

        }
        return ResponseEntity.ok(profitLosses);
    }
}
