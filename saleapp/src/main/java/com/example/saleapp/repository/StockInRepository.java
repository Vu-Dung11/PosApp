package com.example.saleapp.repository;

import com.example.saleapp.entity.StockIn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface StockInRepository extends JpaRepository<StockIn, Long> {

//    @Query(value = "SELECT COALESCE(SUM(total_cost), 0)" +
//            " FROM stock_in " +
//            "WHERE import_date BETWEEN :startDate AND :endDate",
//            nativeQuery = true)
//    Double sumExpense(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
//
//

    @Query(value = "SELECT COALESCE(SUM(total_cost), 0)" +
            " FROM stock_in ",
            nativeQuery = true)
    Double sumExpense();

    List<StockIn> findByImportDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    List<StockIn> findBySupplierId(Long supplierId);

    List<StockIn> findByUserId(Long userId);
}

