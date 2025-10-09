package com.goaltracker.android.di

import com.goaltracker.android.data.local.AppDb
import com.goaltracker.android.data.local.impl.GoalEntityRepoLocalImpl
import com.goaltracker.android.domain.GoalEntityRepo
import com.goaltracker.android.domain.usecases.AddGoalUseCase
import com.goaltracker.android.domain.usecases.LoadAllGoalsUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {

    single {
        AppDb.appDb(context = get())
    }

    single {
        get<AppDb>().goalEntityDao
    }


    single<GoalEntityRepo> {
        GoalEntityRepoLocalImpl(
            dao = get()
        )
    }


    //use cases
    singleOf(::AddGoalUseCase)
    singleOf(::LoadAllGoalsUseCase)

}