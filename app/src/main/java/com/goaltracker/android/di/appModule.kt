package com.goaltracker.android.di

import com.goaltracker.android.ui.state.AddGoalViewModel
import com.goaltracker.android.ui.state.MyGoalScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::AddGoalViewModel)
    viewModelOf(::MyGoalScreenViewModel)
}