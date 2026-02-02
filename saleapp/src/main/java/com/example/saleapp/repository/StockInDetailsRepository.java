package com.example.saleapp.repository;

import com.example.saleapp.entity.StockInDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockInDetailsRepository extends JpaRepository<StockInDetails, Long> {



    List<StockInDetails> findByStockInId(Long stockInId);
    List<StockInDetails> findByProductId(Long productId);
}

