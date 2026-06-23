package com.galloni.projeto_academia.repository;

import com.galloni.projeto_academia.entity.ExerciseModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExerciseRepository extends JpaRepository <ExerciseModel, UUID> {
}
