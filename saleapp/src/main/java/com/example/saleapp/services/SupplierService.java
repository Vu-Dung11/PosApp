package com.example.saleapp.services;

import com.example.saleapp.dto.SupplierDto;
import com.example.saleapp.form.SupplierCreateForm;
import com.example.saleapp.form.SupplierUpdateForm;

import java.util.List;

public interface SupplierService {
    List<SupplierDto> findAll();

    SupplierDto findById(Long id);

    SupplierDto create(SupplierCreateForm form);

    SupplierDto update(Long id, SupplierUpdateForm form);

    void delete(Long id);
}
