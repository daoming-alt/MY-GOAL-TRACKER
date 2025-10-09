package com.goaltracker.android.domain.usecases

import com.goaltracker.android.domain.GoalEntityRepo
import com.goaltracker.android.domain.dto.GoalEntityDto
import com.goaltracker.android.domain.dto.toEntity

class AddGoalUseCase(
    private val repo: GoalEntityRepo
) {
    suspend fun invoke(dto: GoalEntityDto) {
        repo.insert(dto)
    }
}