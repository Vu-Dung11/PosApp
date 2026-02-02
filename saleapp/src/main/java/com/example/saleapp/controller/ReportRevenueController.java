package com.example.saleapp.controller;


import com.example.saleapp.dto.ReportRevenueDto;
import com.example.saleapp.dto.StockInDto;
import com.example.saleapp.services.ReportRevenueService;
import com.example.saleapp.services.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/report")
@Validated
@RequiredArgsConstructor
public class ReportRevenueController {

    private final ReportRevenueService reportRevenueService;

    @GetMapping
    public ReportRevenueDto getReport(){
        return reportRevenueService.getReportRevenue();
    }

}
