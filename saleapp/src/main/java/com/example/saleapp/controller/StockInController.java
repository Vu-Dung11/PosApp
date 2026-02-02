package com.example.saleapp.controller;

import com.example.saleapp.dto.StockInDto;
import com.example.saleapp.form.StockInCreateForm;
import com.example.saleapp.form.StockInUpdateForm;
import com.example.saleapp.services.StockInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/stock-in")
@RequiredArgsConstructor
public class StockInController {

    private final StockInService stockInService;

    @GetMapping
    public List<StockInDto> getAll() {
        return stockInService.findAll();
    }

    @GetMapping("/{id}")
    public StockInDto getById(@PathVariable Long id) {
        return stockInService.findById(id);
    }

    @PostMapping
    public ResponseEntity<StockInDto> create(@Valid @RequestBody StockInCreateForm form) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockInService.create(form));
    }

    @PutMapping("/{id}")
    public StockInDto update(@PathVariable Long id, @Valid @RequestBody StockInUpdateForm form) {
        form.setId(id);
        return stockInService.update(id, form);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        stockInService.delete(id);
    }
}

