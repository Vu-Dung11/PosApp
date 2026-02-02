package com.example.saleapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class StockInDto {
    private Long id;
    private Long supplierId;
    private String supplierName;
    private Long userId;
    private String userName;
    private LocalDateTime importDate;
    private Double totalCost;
    private String notes;
//    private List<StockInDetailsDto> details;
}

