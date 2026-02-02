package com.example.saleapp.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportRevenueDto {
    private Double totalRevenue;// tổng thu
    private Double totalExpense;// Tổng chi
    private Double netProfit; // doanh thu sản phẩm
    private long totalOrdes; // tổng đơn đã bán
    private long totalStockIns;// tổng phiếu nhập
}
