package com.galloni.projeto_academia.repository;

import com.galloni.projeto_academia.entity.WorkoutModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkoutRepository extends JpaRepository <WorkoutModel, UUID> {
    List<WorkoutModel> findByUserId(UUID userId);
}
