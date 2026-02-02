package com.example.saleapp.service;

import com.example.saleapp.dto.ReportRevenueDto;
import com.example.saleapp.repository.OrderRepository;
import com.example.saleapp.repository.StockInRepository;
import com.example.saleapp.services.ReportRevenueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportRevenueServiceImpl implements ReportRevenueService {


    private final OrderServiceImpl orderService;
    private final StockInServiceImpl stockInService;



    @Override
    public ReportRevenueDto getReportRevenue() {
        Double totalRevenue = orderService.totalRevenue();
        Double totalExpense = stockInService.totalExpense();
        Double netProfit = totalRevenue - totalExpense;

        Double ThueThuNhap = (totalExpense * 10)/100;
        log.info("Net Profit: {}", totalRevenue);
        log.info("Net Thuế phải nộp: {}", ThueThuNhap);

        long totalStockIns = stockInService.totalStockIns();
        long totalOrders = orderService.totalOrders();

        return new ReportRevenueDto(totalRevenue, totalExpense, netProfit, totalOrders, totalStockIns);


    }


}
