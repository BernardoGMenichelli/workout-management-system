package com.galloni.projeto_academia.dto;

import com.galloni.projeto_academia.enums.MuscleGroup;

public record ExerciseRecordDto(String name, MuscleGroup muscleGroup, String description) {
}

