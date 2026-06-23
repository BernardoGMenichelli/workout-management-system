package com.galloni.projeto_academia.repository;

import com.galloni.projeto_academia.entity.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository <UserModel, UUID> {
    Optional<UserModel> findByEmail(String email);
}
