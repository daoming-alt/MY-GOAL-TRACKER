package com.goaltracker.android.ui.state

import androidx.lifecycle.ViewModel
import com.goaltracker.android.model.Milestone
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber

data class AddGoalScreenUiState(
    val milestones: List<Milestone> = emptyList(),
    val milestoneTitle: String = "",
    val milestoneDeadline: String = "",
    val milestoneDescription: String = "",
    val name: String = "",
    val deadline: String = "",
)


class AddGoalViewModel : ViewModel() {

    private val _addGoalScreenUiState = MutableStateFlow(AddGoalScreenUiState())
    val addGoalScreenUiState = _addGoalScreenUiState.asStateFlow()

    fun onNameChange(name: String) {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(name = name)
    }

    fun onDeadlineChange(deadline: String) {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(deadline = deadline)
    }

    fun onMilestoneTitleChange(title: String) {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(milestoneTitle = title)
    }

    fun onMilestoneDescriptionChange(description: String) {
        _addGoalScreenUiState.value =
            _addGoalScreenUiState.value.copy(milestoneDescription = description)
    }

    fun onMilestoneDeadlineChange(deadline: String) {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(milestoneDeadline = deadline)
    }

    fun addMilestone() {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(
            milestones = _addGoalScreenUiState.value.milestones.toMutableList().apply {
                add(
                    Milestone(
                        name = _addGoalScreenUiState.value.milestoneTitle,
                        description = _addGoalScreenUiState.value.milestoneDescription,
                        deadLine = _addGoalScreenUiState.value.milestoneDeadline
                    )
                )
            },
            milestoneTitle = "",
            milestoneDescription = "",
            milestoneDeadline = ""
        )
        Timber.d("${_addGoalScreenUiState.value.milestones}")
    }

    fun removeMilestone(milestone: Milestone) {
        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(
            milestoneTitle = milestone.name,
            milestoneDescription = milestone.description,
            milestoneDeadline = milestone.deadLine,
            milestones = _addGoalScreenUiState.value.milestones.minus(milestone)
        )
    }


}