package com.example.saleapp.services;

import com.example.saleapp.dto.UserDto;
import com.example.saleapp.form.UserCreateForm;
import com.example.saleapp.form.UserUpdateForm;

import java.util.List;

public interface UserService {
    List<UserDto> findAll();

    UserDto findById(Long id);

    UserDto create(UserCreateForm form);

    UserDto update(Long id, UserUpdateForm form);

    void delete(Long id);
}
