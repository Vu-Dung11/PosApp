package com.example.saleapp.form;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class StockInUpdateForm {

    @NotNull
    private Long id;

    @NotNull
    private Long supplierId;

    @NotNull
    private Long userId;

    @NotNull
    private LocalDateTime importDate;

    private String notes;

    @NotEmpty
    @Valid
    private List<StockInDetailsUpdateForm> details;
}

