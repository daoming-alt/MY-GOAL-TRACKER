package com.goaltracker.android.domain.dto

import com.goaltracker.android.domain.model.GoalEntity
import com.goaltracker.android.domain.model.Milestone

data class GoalEntityDto(
    val id: Long? = null,
    val name: String,
    val deadLine: String,
    val updatedOn: String,
    val milestones: List<Milestone>? = null
) {


    class Builder {
        private var id: Long? = null
        private var name: String = ""
        private var deadLine: String = ""
        private var updatedOn: String = ""
        private var milestones: MutableList<Milestone>? = null

        fun id(id: Long) = apply { this.id = id }
        fun name(name: String) = apply { this.name = name }
        fun deadLine(deadLine: String) = apply { this.deadLine = deadLine }
        fun updatedOn(updatedOn: String) = apply { this.updatedOn = updatedOn }
        fun milestones(milestones: MutableList<Milestone>) = apply { this.milestones = milestones }
        fun addMilestone(milestone: Milestone) = apply {
            if (milestones == null) {
                milestones = mutableListOf()
            }
            milestones?.add(milestone)
        }

        fun build() = GoalEntityDto(id, name, deadLine, updatedOn, milestones)

    }


}

fun GoalEntityDto.toEntity() = GoalEntity(
    id = id ?: 0, name = name, deadLine = deadLine, updatedOn = updatedOn, milestones = milestones
)
