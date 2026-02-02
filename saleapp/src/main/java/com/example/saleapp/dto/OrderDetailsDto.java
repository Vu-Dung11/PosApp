package com.example.saleapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class OrderDetailsDto {
    private Long id;
    private Long productId;
    private String productName;
    private String productSku;
    private Integer quantity;
    private Double priceAtSale;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

