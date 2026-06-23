package com.galloni.projeto_academia.repository;

import com.galloni.projeto_academia.entity.WorkoutExerciseModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkoutExerciseRepository extends JpaRepository <WorkoutExerciseModel, UUID> {
    List<WorkoutExerciseModel> findByWorkoutId(UUID workoutId);
}
