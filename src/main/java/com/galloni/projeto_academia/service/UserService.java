package com.galloni.projeto_academia.service;

import com.galloni.projeto_academia.dto.UserRecordDto;
import com.galloni.projeto_academia.entity.UserModel;
import com.galloni.projeto_academia.enums.Role;
import com.galloni.projeto_academia.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //save
    @Transactional
    public UserModel saveUser(UserRecordDto dto) {
        UserModel user = new UserModel();

        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(Role.USER);

        return userRepository.save(user);
    }

    //Get all
    public List<UserModel> getAllUsers() {

        return userRepository.findAll();
    }

    //Get
    public UserModel getUserById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found"));
    }

    //Put
    public UserModel updateUser(UUID id, UserRecordDto dto) {
        UserModel user = getUserById(id);
        user.setName(dto.name());
        user.setEmail(dto.email());
        if (dto.password() != null && !dto.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.password()));
        }

        return userRepository.save(user);
    }

    //Delete
    public void deleteUser(UUID id) {
        UserModel user = getUserById(id);

        userRepository.delete(user);
    }
}
