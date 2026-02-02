package com.example.saleapp.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SupplierUpdateForm {

    @NotNull
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 20)
    @Pattern(regexp = "^[0-9+\\-()\\s]*$", message = "Invalid phone number format")
    private String phone;

    @Size(max = 100)
    @Email
    private String email;

    @Size(max = 255)
    private String address;

    @Size(max = 50)
    private String taxCode;
}

