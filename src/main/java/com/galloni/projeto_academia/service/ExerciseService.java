package com.galloni.projeto_academia.service;

import com.galloni.projeto_academia.dto.ExerciseRecordDto;
import com.galloni.projeto_academia.entity.ExerciseModel;
import com.galloni.projeto_academia.repository.ExerciseRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    //save
    @Transactional
    public ExerciseModel saveExercise(ExerciseRecordDto dto) {
        ExerciseModel exercise = new ExerciseModel();

        exercise.setName(dto.name());
        exercise.setMuscleGroup(dto.muscleGroup());
        exercise.setDescription(dto.description());

        return exerciseRepository.save(exercise);
    }

    //Get all
    public List<ExerciseModel> getAllExercise() {
        return exerciseRepository.findAll();
    }

    //Get
    public ExerciseModel getExerciseById (UUID id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found"));
    }

    //Put
    public ExerciseModel updateExercise(UUID id, ExerciseRecordDto dto) {
        ExerciseModel exercise = getExerciseById(id);

        exercise.setName(dto.name());
        exercise.setMuscleGroup(dto.muscleGroup());
        exercise.setDescription(dto.description());

        return exerciseRepository.save(exercise);
    }

    //Delete
    public void deleteExercise(UUID id){
        ExerciseModel exercise = getExerciseById(id);

        exerciseRepository.delete(exercise);
    }
}
