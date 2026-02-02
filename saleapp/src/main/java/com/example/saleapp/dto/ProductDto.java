package com.example.saleapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProductDto {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private Double salePrice;
    private Integer currentStock;
    private String unit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

