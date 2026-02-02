package com.example.saleapp.repository;

import com.example.saleapp.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query(value = "SELECT COALESCE(SUM(total_amount), 0)" +
            " FROM orders ",
            nativeQuery = true)
    Double sumRevenue();
    List<Order> findByOrderDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    List<Order> findByUserId(Long userId);
    List<Order> findByStatus(String status);





}

