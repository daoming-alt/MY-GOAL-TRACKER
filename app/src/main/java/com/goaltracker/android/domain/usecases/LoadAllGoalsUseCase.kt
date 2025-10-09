package com.goaltracker.android.domain.usecases

import com.goaltracker.android.domain.GoalEntityRepo

class LoadAllGoalsUseCase(
    private val repo: GoalEntityRepo
) {
    suspend fun invoke() = repo.getAll()
}