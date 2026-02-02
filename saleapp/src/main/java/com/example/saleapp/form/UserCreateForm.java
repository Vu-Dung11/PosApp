package com.example.saleapp.form;

import com.example.saleapp.entity.User;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class UserCreateForm {

    @NotBlank(message = "Username không được để trống")
    @Size(max = 50)
    private String username;

    @NotBlank(message = "password không được để trống")
    @Size(min = 6, max = 100)
    private String password;

    @NotBlank(message = "fullname không được để trống")
    @Size(max = 100)
    private String fullname;

    @NotBlank(message = "email không được để trống")
    @Length(max = 50)
    @Email(message = "email khong dung dinh dang")
    private String email;

    @NotBlank(message = "role không được để trống")
    @Pattern(regexp = "ADMIN|SALES|INVENTORY_MANAGER")
    private String role;
}

