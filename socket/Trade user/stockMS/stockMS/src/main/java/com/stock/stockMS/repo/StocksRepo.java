package com.stock.stockMS.repo;

import com.stock.stockMS.model.Stocks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StocksRepo extends JpaRepository<Stocks,Integer> {

}
