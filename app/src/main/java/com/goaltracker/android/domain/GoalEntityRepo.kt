package com.goaltracker.android.domain

import com.goaltracker.android.domain.dto.GoalEntityDto
import com.goaltracker.android.domain.model.GoalEntity
import kotlinx.coroutines.flow.Flow

interface GoalEntityRepo {
    suspend fun getAll(): Flow<List<GoalEntity>>
    suspend fun getById(id: Long): GoalEntity?
    suspend fun insert(goalEntity: GoalEntityDto)
    suspend fun update(id: Long, goalEntity: GoalEntityDto)
    suspend fun deleteById(id: Long)
    suspend fun deleteAll()
}