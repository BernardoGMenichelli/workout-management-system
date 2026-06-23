package com.galloni.projeto_academia.dto;

import java.util.UUID;

public record WorkoutExerciseRecordDto(UUID workoutId, UUID exerciseId, Integer sets, Integer reps, Double weight) {
}
