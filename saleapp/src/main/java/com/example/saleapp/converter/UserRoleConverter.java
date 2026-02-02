package com.example.saleapp.converter;

import com.example.saleapp.entity.User;
import jakarta.persistence.AttributeConverter;

public class UserRoleConverter implements AttributeConverter<User.Role, Character> {

    @Override
    public Character convertToDatabaseColumn(User.Role role) {
        if (role == null) {
            return null;
        }
        return role.getCode();
    }

    @Override
    public User.Role convertToEntityAttribute(Character code) {
        if (code == null) {
            return null;
        }
        for (User.Role role : User.Role.values()) {
            if (role.getCode() == code) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown role code: " + code);
    }
}
