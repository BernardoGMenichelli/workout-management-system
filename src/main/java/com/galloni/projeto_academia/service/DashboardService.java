package com.galloni.projeto_academia.service;

import com.galloni.projeto_academia.dto.DashboardResponseDto;
import com.galloni.projeto_academia.repository.ExerciseRepository;
import com.galloni.projeto_academia.repository.UserRepository;
import com.galloni.projeto_academia.repository.WorkoutRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class DashboardService {
    private final UserRepository userRepository;
    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    public DashboardResponseDto getDashboard() {

        return new DashboardResponseDto(
                userRepository.count(),
                workoutRepository.count(),
                exerciseRepository.count()
        );
    }
}
