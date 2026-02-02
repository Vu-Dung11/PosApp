package com.example.saleapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SupplierDto {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String taxCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

