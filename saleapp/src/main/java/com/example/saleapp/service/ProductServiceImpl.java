package com.example.saleapp.service;

import com.example.saleapp.dto.ProductDto;
import com.example.saleapp.entity.Products;
import com.example.saleapp.form.ProductCreateForm;
import com.example.saleapp.form.ProductUpdateForm;
import com.example.saleapp.repository.ProductRepository;
import com.example.saleapp.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<ProductDto> findAll() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto findById(Long id) {
        Products product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return convertToDTO(product);
    }

    @Override
    public ProductDto findBySku(String sku) {
        Products product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found with SKU: " + sku));
        return convertToDTO(product);
    }

    @Override
    public ProductDto create(ProductCreateForm form) {
        if (productRepository.existsBySku(form.getSku())) {
            throw new RuntimeException("Product with SKU already exists: " + form.getSku());
        }
        Products product = new Products();
        applyCreateForm(product, form);
        return convertToDTO(productRepository.save(product));
    }

    @Override
    public ProductDto update(Long id, ProductUpdateForm form) {
        Products product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (!product.getSku().equals(form.getSku()) &&
                productRepository.existsBySku(form.getSku())) {
            throw new RuntimeException("Product with SKU already exists: " + form.getSku());
        }

        applyUpdateForm(product, form);
        return convertToDTO(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private void applyCreateForm(Products product, ProductCreateForm form) {
        product.setSku(form.getSku());
        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setSalePrice(form.getSalePrice());
        product.setCurrentStock(form.getCurrentStock() != null ? form.getCurrentStock() : 0);
        product.setUnit(form.getUnit());
    }

    private void applyUpdateForm(Products product, ProductUpdateForm form) {
        product.setSku(form.getSku());
        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setSalePrice(form.getSalePrice());
        if (form.getCurrentStock() != null) {
            product.setCurrentStock(form.getCurrentStock());
        }
        product.setUnit(form.getUnit());
    }

    private ProductDto convertToDTO(Products product) {
        return modelMapper.map(product, ProductDto.class);
    }
}