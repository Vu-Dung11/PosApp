package com.example.saleapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderDto {
    private Long id;
    private Long userId;
    private String userName;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private String status;
    private String customerName;
    private String customerPhone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
//    private List<OrderDetailsDto> details;
}

