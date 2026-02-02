package com.example.saleapp.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreateForm {

    @NotBlank
    @Size(max = 50)
    private String sku;

    @NotBlank
    @Size(max = 200)
    private String name;



    

    private String description;

    @NotNull
    @PositiveOrZero
    private Double salePrice;

    @NotNull
    @PositiveOrZero
    private Integer currentStock;

    @NotBlank
    @Size(max = 20)
    private String unit;
}

