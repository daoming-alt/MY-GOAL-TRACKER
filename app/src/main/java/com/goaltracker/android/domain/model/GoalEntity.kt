package com.goaltracker.android.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.goaltracker.android.domain.dto.GoalEntityDto
import kotlinx.serialization.Serializable

@Serializable
@Entity
data class GoalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name: String,
    val deadLine: String,
    val updatedOn: String,
    val milestones: List<Milestone>? = null
)

fun GoalEntity.toDto() = GoalEntityDto(
    id = id,
    name = name,
    deadLine = deadLine,
    updatedOn = updatedOn,
    milestones = milestones
)


