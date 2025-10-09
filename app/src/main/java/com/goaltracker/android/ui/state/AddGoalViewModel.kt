package com.goaltracker.android.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goaltracker.android.domain.dto.GoalEntityDto
import com.goaltracker.android.domain.model.Milestone
import com.goaltracker.android.domain.usecases.AddGoalUseCase
import com.goaltracker.android.util.DateUtils
import com.goaltracker.android.util.DateUtils.toFormattedDate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

data class AddGoalScreenUiState(
    val milestones: List<Milestone> = emptyList(),
    val milestoneTitle: String = "",
    val milestoneDeadline: String = "",
    val milestoneDescription: String = "",
    val name: String = "",
    val deadline: String? = "",
)


class AddGoalViewModel(
    private val addGoalUseCase: AddGoalUseCase,
) : ViewModel() {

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

    fun removeMilestone(index: Int) {
        if (index > _addGoalScreenUiState.value.milestones.size)
            return

        val milestone = _addGoalScreenUiState.value.milestones[index]

        _addGoalScreenUiState.value = _addGoalScreenUiState.value.copy(
            milestoneTitle = milestone.name,
            milestoneDescription = milestone.description,
            milestoneDeadline = milestone.deadLine,
            milestones = _addGoalScreenUiState.value.milestones.toMutableList()
                .apply { removeAt(index) }.toList()
        )
    }

    fun saveGoal() {
        viewModelScope.launch {

            if (_addGoalScreenUiState.value.name.isEmpty())
                return@launch

            addGoalUseCase.invoke(
                dto = GoalEntityDto
                    .Builder()
                    .apply {
                        name(_addGoalScreenUiState.value.name)
                        deadLine(_addGoalScreenUiState.value.deadline ?: "")
                        _addGoalScreenUiState.value.milestones.forEach {
                            addMilestone(it)
                        }
                        updatedOn(
                            System.currentTimeMillis().toFormattedDate(DateUtils.FORMAT_DAY_NAME)
                        )
                    }.build()
            )
            _addGoalScreenUiState.value = AddGoalScreenUiState()
        }
    }

}