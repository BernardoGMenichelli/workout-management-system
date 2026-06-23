package com.galloni.projeto_academia.dto;

import java.util.UUID;

public record WorkoutExerciseResponseDto(UUID id, String workoutName, UUID workoutId, String exerciseName, UUID exerciseId, Integer sets, Integer reps, Double weight) {
}