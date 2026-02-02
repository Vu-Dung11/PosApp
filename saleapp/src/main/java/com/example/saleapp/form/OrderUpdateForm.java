package com.example.saleapp.form;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderUpdateForm {

    @NotNull
    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private LocalDateTime orderDate;

    @NotBlank
    @Size(max = 20)
    private String status;

    @Size(max = 100)
    private String customerName;

    @Size(max = 20)
    @Pattern(regexp = "^[0-9+\\-()\\s]*$", message = "Invalid phone number format")
    private String customerPhone;

    @NotEmpty
    @Valid
    private List<OrderDetailsUpdateForm> details;
}

