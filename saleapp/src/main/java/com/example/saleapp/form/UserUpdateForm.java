package com.example.saleapp.form;

import com.example.saleapp.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class UserUpdateForm {

    @NotBlank
    @Size(max = 50)
    private String username;

    @Size(min = 6, max = 100)
    private String password;

    @NotBlank
    @Size(max = 100)
    private String fullname;

    @NotBlank
    @Length(max = 50)
    private String email;

    @NotNull
    private User.Role role;
}

