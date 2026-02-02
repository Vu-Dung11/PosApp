package com.example.saleapp.service;

import com.example.saleapp.dto.SupplierDto;
import com.example.saleapp.entity.Suppliers;
import com.example.saleapp.form.SupplierCreateForm;
import com.example.saleapp.form.SupplierUpdateForm;
import com.example.saleapp.repository.SupplierRepository;
import com.example.saleapp.services.SupplierService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<SupplierDto> findAll() {
        return supplierRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SupplierDto findById(Long id) {
        Suppliers supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
        return convertToDTO(supplier);
    }

    @Override
    public SupplierDto create(SupplierCreateForm form) {
        Suppliers supplier = new Suppliers();
        applyForm(supplier, form);
        return convertToDTO(supplierRepository.save(supplier));
    }

    @Override
    public SupplierDto update(Long id, SupplierUpdateForm form) {
        Suppliers supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
        applyForm(supplier, form);
        return convertToDTO(supplierRepository.save(supplier));
    }

    @Override
    public void delete(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new RuntimeException("Supplier not found with id: " + id);
        }
        supplierRepository.deleteById(id);
    }

    private void applyForm(Suppliers supplier, SupplierCreateForm form) {
        supplier.setName(form.getName());
        supplier.setPhone(form.getPhone());
        supplier.setEmail(form.getEmail());
        supplier.setAddress(form.getAddress());
        supplier.setTaxCode(form.getTaxCode());
    }

    private void applyForm(Suppliers supplier, SupplierUpdateForm form) {
        supplier.setName(form.getName());
        supplier.setPhone(form.getPhone());
        supplier.setEmail(form.getEmail());
        supplier.setAddress(form.getAddress());
        supplier.setTaxCode(form.getTaxCode());
    }

    private SupplierDto convertToDTO(Suppliers supplier) {
        return modelMapper.map(supplier, SupplierDto.class);
    }
}