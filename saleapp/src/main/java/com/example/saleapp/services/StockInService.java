package com.example.saleapp.services;

import com.example.saleapp.dto.StockInDto;
import com.example.saleapp.form.StockInCreateForm;
import com.example.saleapp.form.StockInUpdateForm;

import java.util.List;

public interface StockInService {
    List<StockInDto> findAll();

    StockInDto findById(Long id);

    StockInDto create(StockInCreateForm form);

    StockInDto update(Long id, StockInUpdateForm form);

    void delete(Long id);

    long totalStockIns(); // tổng phiếu nhập

    Double totalExpense();

}
