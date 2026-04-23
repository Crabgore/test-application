package com.example.network.usecases

import com.example.core.models.WorkoutDTO
import com.example.network.models.toDTO
import com.example.network.services.NetworkService

interface GetWorkoutUseCase {

    suspend operator fun invoke(id: Int): Result<WorkoutDTO>
}

internal class GetWorkoutUseCaseImpl(
    private val service: NetworkService,
) : GetWorkoutUseCase {

    override suspend operator fun invoke(id: Int): Result<WorkoutDTO> = runCatching {
        return runCatching {
            service
                .getWorkout(id)
                .toDTO()
        }
    }
}