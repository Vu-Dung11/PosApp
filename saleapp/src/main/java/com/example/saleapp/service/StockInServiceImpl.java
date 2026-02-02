package com.example.saleapp.service;

import com.example.saleapp.dto.StockInDetailsDto;
import com.example.saleapp.dto.StockInDto;
import com.example.saleapp.entity.Products;
import com.example.saleapp.entity.StockIn;
import com.example.saleapp.entity.StockInDetails;
import com.example.saleapp.entity.Suppliers;
import com.example.saleapp.entity.User;
import com.example.saleapp.form.StockInCreateForm;
import com.example.saleapp.form.StockInDetailsCreateForm;
import com.example.saleapp.form.StockInDetailsUpdateForm;
import com.example.saleapp.form.StockInUpdateForm;
import com.example.saleapp.repository.ProductRepository;
import com.example.saleapp.repository.StockInDetailsRepository;
import com.example.saleapp.repository.StockInRepository;
import com.example.saleapp.repository.SupplierRepository;
import com.example.saleapp.repository.UserRepository;
import com.example.saleapp.services.StockInService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class StockInServiceImpl implements StockInService {

    private final StockInRepository stockInRepository;
    private final StockInDetailsRepository stockInDetailsRepository;
    private final SupplierRepository supplierRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public List<StockInDto> findAll() {
        return stockInRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StockInDto findById(Long id) {
        StockIn stockIn = stockInRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StockIn not found with id: " + id));
        return convertToDTO(stockIn);
    }

    @Override
    public StockInDto create(StockInCreateForm form) {

        StockIn stockIn = new StockIn();



        stockIn.setSupplier(findSupplier(form.getSupplierId()));

        stockIn.setUser(findUser(form.getUserId()));

        stockIn.setImportDate(LocalDateTime.now());
        var note = form.getNotes();
        stockIn.setNotes(note != null ? note : "");

        stockIn.setStockInDetails(new ArrayList<>());
        var detailsEntities = new ArrayList<StockInDetails>();

        double totalCost = 0.0;

        for (StockInDetailsCreateForm detailForm : form.getDetails()) {
            totalCost += addDetail(stockIn, detailForm);
        }

        stockIn.setTotalCost(totalCost);
        StockIn savedStockIn = stockInRepository.save(stockIn);
        return convertToDTO(savedStockIn);
    }

    @Override
    public StockInDto update(Long id, StockInUpdateForm form) {
        StockIn stockIn = stockInRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StockIn not found with id: " + id));

        revertStockQuantities(stockIn.getStockInDetails());
        stockInDetailsRepository.deleteAll(stockIn.getStockInDetails());
        stockIn.getStockInDetails().clear();

        stockIn.setSupplier(findSupplier(form.getSupplierId()));
        stockIn.setUser(findUser(form.getUserId()));
        stockIn.setImportDate(form.getImportDate());
        stockIn.setNotes(form.getNotes());

        double totalCost = 0.0;
        List<StockInDetails> newDetails = new ArrayList<>();
        for (StockInDetailsUpdateForm detailForm : form.getDetails()) {
            StockInDetails detail = buildDetail(stockIn, detailForm);
            newDetails.add(detail);
            totalCost += detail.getQuantity() * detail.getImportPrice();

            Products product = detail.getProduct();
            product.setCurrentStock(product.getCurrentStock() + detail.getQuantity());
            productRepository.save(product);
        }
        stockIn.setStockInDetails(newDetails);
        stockIn.setTotalCost(totalCost);

        StockIn updatedStockIn = stockInRepository.save(stockIn);
        return convertToDTO(updatedStockIn);
    }

    @Override
    public void delete(Long id) {
        StockIn stockIn = stockInRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StockIn not found with id: " + id));

        revertStockQuantities(stockIn.getStockInDetails());
        stockInRepository.deleteById(id);
    }

    @Override
    public long totalStockIns(){
        return stockInRepository.count();
    }

    @Override
    public Double totalExpense() {
        return stockInRepository.sumExpense();
    }

    private double addDetail(StockIn stockIn, StockInDetailsCreateForm detailForm) {
        StockInDetails detail = buildDetail(stockIn, detailForm);
        stockIn.getStockInDetails().add(detail);

        double amount = detail.getQuantity() * detail.getImportPrice();
        Products product = detail.getProduct();
        product.setCurrentStock(product.getCurrentStock() + detail.getQuantity());
        productRepository.save(product);

        return amount;
    }

    private StockInDetails buildDetail(StockIn stockIn, StockInDetailsCreateForm detailForm) {
        Products product = findProduct(detailForm.getProductId());

        StockInDetails detail = new StockInDetails();
        detail.setStockIn(stockIn);
        detail.setProduct(product);
        detail.setQuantity(detailForm.getQuantity());
        detail.setImportPrice(detailForm.getImportPrice());
        return detail;
    }

    private StockInDetails buildDetail(StockIn stockIn, StockInDetailsUpdateForm detailForm) {
        Products product = findProduct(detailForm.getProductId());

        StockInDetails detail = new StockInDetails();
        detail.setStockIn(stockIn);
        detail.setProduct(product);
        detail.setQuantity(detailForm.getQuantity());
        detail.setImportPrice(detailForm.getImportPrice());
        return detail;
    }

    private void revertStockQuantities(List<StockInDetails> details) {
        if (details == null) {
            return;
        }
        for (StockInDetails detail : details) {
            Products product = detail.getProduct();
            product.setCurrentStock(product.getCurrentStock() - detail.getQuantity());
            productRepository.save(product);
        }
    }

    private Suppliers findSupplier(Long supplierId) {
        return supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + supplierId));
    }

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }

    private Products findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
    }

    private StockInDto convertToDTO(StockIn stockIn) {
        StockInDto dto = new StockInDto();
        dto.setId(stockIn.getId());
        dto.setSupplierId(stockIn.getSupplier().getId());
        dto.setSupplierName(stockIn.getSupplier().getName());
        dto.setUserId(stockIn.getUser().getId());
        dto.setUserName(stockIn.getUser().getFullname());
        dto.setImportDate(stockIn.getImportDate());
        dto.setTotalCost(stockIn.getTotalCost());
        dto.setNotes(stockIn.getNotes());

//        if (stockIn.getStockInDetails() != null) {
//            dto.setDetails(stockIn.getStockInDetails().stream()
//                    .map(this::convertDetail)
//                    .collect(Collectors.toList()));
//        }
        return dto;
    }

    private StockInDetailsDto convertDetail(StockInDetails detail) {
        StockInDetailsDto dto = new StockInDetailsDto();
        dto.setId(detail.getId());
        dto.setProductId(detail.getProduct().getId());
        dto.setProductName(detail.getProduct().getName());
        dto.setProductSku(detail.getProduct().getSku());
        dto.setQuantity(detail.getQuantity());
        dto.setImportPrice(detail.getImportPrice());
        return dto;
    }
}