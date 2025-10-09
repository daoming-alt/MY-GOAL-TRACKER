package com.goaltracker.android.data.local.util

import androidx.room.TypeConverter
import com.goaltracker.android.domain.model.Milestone
import kotlinx.serialization.json.Json


class Converters {

    @TypeConverter
    fun fromMilestones(milestones: List<Milestone>): String {
        return Json.encodeToString(milestones)
    }

    @TypeConverter
    fun toMilestones(milestones: String): List<Milestone> {
        return Json.decodeFromString(milestones)
    }


}