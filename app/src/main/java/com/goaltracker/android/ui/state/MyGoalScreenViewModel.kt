package com.goaltracker.android.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goaltracker.android.domain.model.toDto
import com.goaltracker.android.domain.usecases.LoadAllGoalsUseCase
import com.goaltracker.android.ui.screens.MyGoalsScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MyGoalScreenViewModel(
    private val loadAllGoalsUseCase: LoadAllGoalsUseCase
) : ViewModel() {


    private val _myGoalsScreenUiState = MutableStateFlow(MyGoalsScreenUiState())
    val myGoalsScreenUiState = _myGoalsScreenUiState.asStateFlow()

    init {
        loadAndObserveAllGoals()
    }

    fun loadAndObserveAllGoals() {
        viewModelScope.launch {
            loadAllGoalsUseCase
                .invoke()
                .collect { goalEntities ->
                    _myGoalsScreenUiState.update {
                        it.copy(myGoals = goalEntities.map { it.toDto() })
                    }
                }
        }
    }


}