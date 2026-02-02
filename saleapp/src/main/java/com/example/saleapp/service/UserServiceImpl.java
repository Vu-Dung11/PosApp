package com.example.saleapp.service;

import com.example.saleapp.dto.UserDto;
import com.example.saleapp.entity.User;
import com.example.saleapp.form.UserCreateForm;
import com.example.saleapp.form.UserUpdateForm;
import com.example.saleapp.repository.UserRepository;
import com.example.saleapp.services.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {

    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    private ModelMapper modelMapper;

    @Override
    public List<UserDto> findAll() {
        var user = userRepository.findAll();
        return user
                .stream()
                .map(user1 -> modelMapper.map(user1, UserDto.class))
                .toList();
    }

    @Override
    public UserDto findById(Long id) {
//        lỗi  vì findbyId chỉ trả về optional
//        var user = userRepository.findById(id);
//        return modelMapper.map(user, UserDto.class);

        return userRepository.findById(id)
                .map(user -> modelMapper.map(user, UserDto.class))
                .orElse(null);
    }


    @Override
    public UserDto create(UserCreateForm form) {
        var user = modelMapper.map(form, User.class);
        var encodedPass = passwordEncoder.encode(form.getPassword());
        user.setPassword(encodedPass);
        var savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto update(Long id, UserUpdateForm form) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        // phải check trường hợp nếu username sắp cập nhật mà giống với user name đã có sẵn trong
        // db thì không được sửa.
        if (!user.getUsername().equals(form.getUsername()) &&
                // th không bằng với username cũ sau đó check trong db các tk còn lại
                userRepository.existsByUsername(form.getUsername())
        ) {
            throw new RuntimeException("Username " + form.getUsername() + " already exists");
        }
        // sau khi da check khong trung username va dung id
        // truoc khi luu phai encode lai mk

        if (form.getPassword() != null && !form.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(form.getPassword()));
        }
        user.setUsername(form.getUsername());
        user.setFullname(form.getFullname());
        user.setRole(form.getRole());
        // save dbase
        var savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id))
            throw new RuntimeException("user not found with id: " + id);
        userRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String input) throws UsernameNotFoundException {
        var user = userRepository.findByUsernameOrEmail(input, input);
        if (user == null) throw new UsernameNotFoundException(input);
        var role = user.getRole().name();
        var authorities = AuthorityUtils.createAuthorityList(role);
        return new org.springframework.security.core.userdetails.User(
                input,
                user.getPassword(),
                authorities
        );
    }
}

