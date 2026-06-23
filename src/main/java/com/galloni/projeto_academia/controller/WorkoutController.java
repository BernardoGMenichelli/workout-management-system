package com.galloni.projeto_academia.controller;

import com.galloni.projeto_academia.dto.WorkoutRecordDto;
import com.galloni.projeto_academia.entity.WorkoutModel;
import com.galloni.projeto_academia.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping
    public ResponseEntity<WorkoutModel> saveWorkout(@RequestBody @Valid WorkoutRecordDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workoutService.saveWorkout(dto));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutModel>> getAllWorkouts() {
        return ResponseEntity.ok(workoutService.getAllWorkouts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutModel> getWorkoutById (@PathVariable UUID id) {
        return ResponseEntity.ok(workoutService.getWorkoutById(id)
        );
    }

    @GetMapping("/users/{userId}/workouts")
    public ResponseEntity<List<WorkoutModel>> getUserWorkouts(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                workoutService.getWorkoutsByUserId(userId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutModel> updateWorkout(@PathVariable UUID id, @RequestBody @Valid WorkoutRecordDto dto) {
        return ResponseEntity.ok(workoutService.updateWorkout(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable UUID id) {
        workoutService.deleteWorkout(id);
        return ResponseEntity.noContent().build();
    }
}