package com.galloni.projeto_academia.controller;

import com.galloni.projeto_academia.dto.ExerciseRecordDto;
import com.galloni.projeto_academia.entity.ExerciseModel;
import com.galloni.projeto_academia.service.ExerciseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    @PostMapping
    public ResponseEntity<ExerciseModel> saveExercise(@RequestBody @Valid ExerciseRecordDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(exerciseService.saveExercise(dto));
    }

    @GetMapping
    public ResponseEntity<List<ExerciseModel>> getAllExercises() {
        return ResponseEntity.ok(exerciseService.getAllExercise());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExerciseModel> getExerciseById (@PathVariable UUID id) {
        return ResponseEntity.ok(exerciseService.getExerciseById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExerciseModel> updateExercise(@PathVariable UUID id, @RequestBody @Valid ExerciseRecordDto dto) {
        return ResponseEntity.ok(exerciseService.updateExercise(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable UUID id) {
        exerciseService.deleteExercise(id);
        return ResponseEntity.noContent().build();
    }
}
