package com.galloni.projeto_academia.service;

import com.galloni.projeto_academia.dto.WorkoutRecordDto;
import com.galloni.projeto_academia.entity.UserModel;
import com.galloni.projeto_academia.entity.WorkoutModel;
import com.galloni.projeto_academia.repository.UserRepository;
import com.galloni.projeto_academia.repository.WorkoutRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    //save
    @Transactional
    public WorkoutModel saveWorkout(WorkoutRecordDto dto){
        UserModel user = userRepository.findById(dto.userId()).orElseThrow(() -> new RuntimeException("User not found"));

        WorkoutModel workout = new WorkoutModel();

        workout.setName(dto.name());
        workout.setGoal(dto.goal());
        workout.setCreatedAt(LocalDate.now());
        workout.setUser(user);

        return workoutRepository.save(workout);
    }

    //Get all
    public List<WorkoutModel> getAllWorkouts() {
        return workoutRepository.findAll();
    }

    //Get
    public WorkoutModel getWorkoutById (UUID id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found"));
    }

    //Fetch all workouts from a user
    public List<WorkoutModel> getWorkoutsByUserId(UUID userId) {

        return workoutRepository.findByUserId(userId);
    }

    //Put
    public WorkoutModel updateWorkout(UUID id, WorkoutRecordDto dto) {
        WorkoutModel workout = getWorkoutById(id);

        UserModel user = userRepository.findById(dto.userId()).orElseThrow(() -> new RuntimeException("User not found"));

        workout.setName(dto.name());
        workout.setGoal(dto.goal());
        workout.setCreatedAt(LocalDate.now());
        workout.setUser(user);

        return workoutRepository.save(workout);
    }

    //Delete
    public void deleteWorkout(UUID id){
        WorkoutModel workout = getWorkoutById(id);

        workoutRepository.delete(workout);
    }
}
