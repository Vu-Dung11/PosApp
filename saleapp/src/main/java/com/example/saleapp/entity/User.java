package com.example.saleapp.entity;

import com.example.saleapp.converter.UserRoleConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "username", length = 50, nullable = false, unique = true)
    private String username;
    
    @Column(name = "password", length = 100, nullable = false)
    private String password;
    
    @Column(name = "fullname", length = 100, nullable = false)
    private String fullname;
    
    @Column(name = "role", nullable = false)
    @Convert(converter = UserRoleConverter.class)
    private Role role;

    @Column(name = "email",length = 50, nullable = false)
    private String email;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<StockIn> stockIns;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;


    public enum Role {
        ADMIN('A'),
        SALES('S'),
        INVENTORY_MANAGER('I');

        private final char code;

        Role(char code) {
            this.code = code;
        }
        
        public char getCode() {
            return code;
        }
    }
}
