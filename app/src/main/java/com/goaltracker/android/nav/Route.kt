package com.goaltracker.android.nav

import kotlinx.serialization.Serializable

@Serializable
sealed class Route {

    @Serializable
    data object OnBoarding : Route()


    @Serializable
    data object MyProfile : Route()

    @Serializable
    data object AddGoal : Route()

    @Serializable
    data class ViewGoal(val id: Int) : Route()

    @Serializable
    data object MyGoals : Route()
}
