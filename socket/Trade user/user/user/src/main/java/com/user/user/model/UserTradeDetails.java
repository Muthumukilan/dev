package com.user.user.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTradeDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_account_id")
    private UserAccount userAccount;

    private String stockCode;
    private String stockName;
    private String parentBrand;
    private double stockBoughtPrice;
    private double stockSoldPrice;
    private String TradeStatus;
    private int stockQuantity;
    private boolean isSold;
}
