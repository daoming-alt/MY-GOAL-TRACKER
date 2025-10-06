package com.goaltracker.android.di

import com.goaltracker.android.ui.state.AddGoalViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::AddGoalViewModel)
}