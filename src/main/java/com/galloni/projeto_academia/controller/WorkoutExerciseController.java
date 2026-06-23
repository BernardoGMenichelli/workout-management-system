package com.galloni.projeto_academia.controller;

import com.galloni.projeto_academia.dto.WorkoutExerciseRecordDto;
import com.galloni.projeto_academia.dto.WorkoutExerciseResponseDto;
import com.galloni.projeto_academia.service.WorkoutExerciseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/workout-exercises")
public class WorkoutExerciseController {

    private final WorkoutExerciseService workoutExerciseService;

    @PostMapping
    public ResponseEntity<WorkoutExerciseResponseDto> saveWorkoutExercise(@RequestBody @Valid WorkoutExerciseRecordDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workoutExerciseService.saveWorkoutExercise(dto));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutExerciseResponseDto>> getAllWorkoutExercises() {
        return ResponseEntity.ok(workoutExerciseService.getAllWorkoutExercises());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutExerciseResponseDto> getWorkoutExerciseById(@PathVariable UUID id) {
        return ResponseEntity.ok(workoutExerciseService.getWorkoutExerciseById(id));
    }

    @GetMapping("/workouts/{workoutId}/exercises")
    public ResponseEntity<List<WorkoutExerciseResponseDto>> getWorkoutExercises(@PathVariable UUID workoutId) {
        return ResponseEntity.ok(workoutExerciseService.getExercisesByWorkoutId(workoutId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutExerciseResponseDto> updateWorkoutExercise(@PathVariable UUID id, @RequestBody @Valid WorkoutExerciseRecordDto dto) {
        return ResponseEntity.ok(workoutExerciseService.updateWorkoutExercise(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkoutExercise(@PathVariable UUID id) {
        workoutExerciseService.deleteWorkoutExercise(id);
        return ResponseEntity.noContent().build();
    }
}