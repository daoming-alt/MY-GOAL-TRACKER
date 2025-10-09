package com.goaltracker.android.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Milestone(
    val deadLine: String = "",
    val name: String = "",
    val description: String = "",
)
