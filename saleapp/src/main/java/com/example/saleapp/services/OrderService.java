package com.example.saleapp.services;

import com.example.saleapp.dto.OrderDto;
import com.example.saleapp.form.OrderCreateForm;
import com.example.saleapp.form.OrderUpdateForm;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderService {
    List<OrderDto> findAll();

    OrderDto findById(Long id);

    List<OrderDto> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    OrderDto create(OrderCreateForm form);

    OrderDto update(Long id, OrderUpdateForm form);

    void delete(Long id);

    long totalOrders();
    Double totalRevenue();



}
