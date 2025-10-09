package com.goaltracker.android.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.R
import com.goaltracker.android.domain.model.Milestone
import com.goaltracker.android.ui.state.AddGoalScreenUiState

@Composable
fun FillKpiScreen(
    uiState: AddGoalScreenUiState = AddGoalScreenUiState(),
    milestones: List<Milestone>? = null,
    onDeadLineUpdate: (String) -> Unit = {},
    onActionUpdate: (String) -> Unit = {},
    onDescriptionUpdate: (String) -> Unit = {},
    onSaveMilestone: () -> Unit = {},
    onRemoveMilestone: (Int) -> Unit = {},
    onSave: () -> Unit = {}
) {

    val common = listOf(
        "Days streak"
    )

//    Scaffold { paddingValues ->
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp
                    )
                ) {
                    append(stringResource(R.string.set_goal_parameters))
                }

                append("\n")

                withStyle(
                    SpanStyle(
                        fontWeight = FontWeight.Light,
                        fontSize = 18.sp
                    )
                ) {
                    append("Use these to track your goals success/completion.")
                }
            },
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
            fontFamily = LocalFontFamily.current
        )

        KpiInput(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            title = "Add Milestone",
            datePickerMaxDate = null,
            name = uiState.milestoneTitle,
            description = uiState.milestoneDescription,
            deadline = uiState.milestoneDeadline,
            onAddMilestone = onSaveMilestone,
            onActionUpdate = onActionUpdate,
            onDescriptionUpdate = onDescriptionUpdate,
            onDeadlineUpdate = onDeadLineUpdate
        )

        AnimatedVisibility(
            visible = uiState.milestones.isNotEmpty(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                milestones?.forEachIndexed { index, milestone ->
                    Box(
                        modifier = Modifier
                            .border(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.LightGray,
                                width = 1.dp
                            )
                            .padding(4.dp)
                            .clickable {
                                onRemoveMilestone(index)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                val formattedDate =
                                    milestone.deadLine
                                withStyle(
                                    SpanStyle(
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                ) {
                                    append(formattedDate.substring(0, 1))
                                }

                            },
                            fontFamily = LocalFontFamily.current,
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }

            }
        }


        SettingRowItem(
            title = buildAnnotatedString { append("SAVE") },
            modifier = Modifier.padding(horizontal = 12.dp),
            centerTitle = true,
            trailing = null,
            shape = RoundedCornerShape(50),
            shadow = 3,
            onClick = onSave
        )


    }
//    }

}


@Preview
@Composable
private fun FillKpiScreenPrev() {
    FillKpiScreen()
}