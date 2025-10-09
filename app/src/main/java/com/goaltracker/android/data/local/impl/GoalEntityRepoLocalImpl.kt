package com.goaltracker.android.data.local.impl

import com.goaltracker.android.data.local.dao.GoalEntityDao
import com.goaltracker.android.domain.GoalEntityRepo
import com.goaltracker.android.domain.dto.GoalEntityDto
import com.goaltracker.android.domain.dto.toEntity

class GoalEntityRepoLocalImpl(
    private val dao: GoalEntityDao
) : GoalEntityRepo {

    override suspend fun getAll() = dao.getAll()

    override suspend fun getById(id: Long) = dao.getById(id)

    override suspend fun deleteById(id: Long) = dao.deleteById(id)

    override suspend fun deleteAll() = dao.deleteAll()

    override suspend fun insert(goalEntity: GoalEntityDto) = dao.insert(goalEntity.toEntity())

    override suspend fun update(id: Long, goalEntity: GoalEntityDto) = dao.update(
        id, goalEntity.name, goalEntity.deadLine, goalEntity.milestones.toString()
    )


}