package com.galloni.projeto_academia.service;

import com.galloni.projeto_academia.dto.WorkoutExerciseRecordDto;
import com.galloni.projeto_academia.dto.WorkoutExerciseResponseDto;
import com.galloni.projeto_academia.entity.ExerciseModel;
import com.galloni.projeto_academia.entity.WorkoutExerciseModel;
import com.galloni.projeto_academia.entity.WorkoutModel;
import com.galloni.projeto_academia.repository.ExerciseRepository;
import com.galloni.projeto_academia.repository.WorkoutExerciseRepository;
import com.galloni.projeto_academia.repository.WorkoutRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class WorkoutExerciseService {

    private final WorkoutExerciseRepository workoutExerciseRepository;
    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    //save
    @Transactional
    public WorkoutExerciseResponseDto saveWorkoutExercise(WorkoutExerciseRecordDto dto){
        WorkoutModel workout = workoutRepository.findById(dto.workoutId())
                .orElseThrow(() -> new RuntimeException("Workout with id " + dto.workoutId() + " not found"));

        ExerciseModel exercise = exerciseRepository.findById(dto.exerciseId())
                .orElseThrow(() -> new RuntimeException("Exercise with id " + dto.exerciseId() + " not found"));

        WorkoutExerciseModel we = new WorkoutExerciseModel();
        we.setWorkout(workout);
        we.setExercise(exercise);
        we.setSets(dto.sets());
        we.setReps(dto.reps());
        we.setWeight(dto.weight());

        WorkoutExerciseModel saved = workoutExerciseRepository.save(we);
        return toResponseDto(saved);
    }

    //Get all - RETORNANDO DTO
    public List<WorkoutExerciseResponseDto> getAllWorkoutExercises() {
        return workoutExerciseRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    //Get
    public WorkoutExerciseResponseDto getWorkoutExerciseById(UUID id) {
        WorkoutExerciseModel we = workoutExerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkoutExercise not found"));
        return toResponseDto(we);
    }

    private WorkoutExerciseResponseDto toResponseDto(WorkoutExerciseModel we) {
        return new WorkoutExerciseResponseDto(
                we.getId(),
                we.getWorkout().getName(),
                we.getWorkout().getId(),
                we.getExercise().getName(),
                we.getExercise().getId(),
                we.getSets(),
                we.getReps(),
                we.getWeight()
        );
    }

    // Retorna DTOs filtrados por workout
    public List<WorkoutExerciseResponseDto> getExercisesByWorkoutId(UUID workoutId) {
        return workoutExerciseRepository.findByWorkoutId(workoutId)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    //Put - RETORNANDO DTO
    @Transactional
    public WorkoutExerciseResponseDto updateWorkoutExercise(UUID id, WorkoutExerciseRecordDto dto) {
        WorkoutModel workout = workoutRepository.findById(dto.workoutId())
                .orElseThrow(() -> new RuntimeException("Workout with id " + dto.workoutId() + " not found"));

        ExerciseModel exercise = exerciseRepository.findById(dto.exerciseId())
                .orElseThrow(() -> new RuntimeException("Exercise with id " + dto.exerciseId() + " not found"));

        WorkoutExerciseModel we = workoutExerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkoutExercise not found"));

        we.setWorkout(workout);
        we.setExercise(exercise);
        we.setSets(dto.sets());
        we.setReps(dto.reps());
        we.setWeight(dto.weight());

        WorkoutExerciseModel updated = workoutExerciseRepository.save(we);
        return toResponseDto(updated);
    }

    //Delete
    @Transactional
    public void deleteWorkoutExercise(UUID id){
        WorkoutExerciseModel we = workoutExerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkoutExercise not found"));
        workoutExerciseRepository.delete(we);
    }
}