package com.example.saleapp.services;

import com.example.saleapp.dto.ProductDto;
import com.example.saleapp.form.ProductCreateForm;
import com.example.saleapp.form.ProductUpdateForm;

import java.util.List;

public interface ProductService {
    List<ProductDto> findAll();

    ProductDto findById(Long id);

    ProductDto findBySku(String sku);

    ProductDto create(ProductCreateForm form);

    ProductDto update(Long id, ProductUpdateForm form);

    void delete(Long id);
}
