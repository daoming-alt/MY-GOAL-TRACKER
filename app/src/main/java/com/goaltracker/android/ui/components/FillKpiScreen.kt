package com.goaltracker.android.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.R
import com.goaltracker.android.model.Milestone
import com.goaltracker.android.ui.state.AddGoalScreenUiState
import com.goaltracker.android.util.DateUtils
import com.goaltracker.android.util.DateUtils.toFormattedDate
import com.goaltracker.android.util.SettingRowItem

@Composable
fun FillKpiScreen(
    uiState: AddGoalScreenUiState = AddGoalScreenUiState(),
    milestones: List<Milestone>? = null,
    onDeadLineUpdate: (String) -> Unit = {},
    onActionUpdate: (String) -> Unit = {},
    onDescriptionUpdate: (String) -> Unit = {},
    onSaveMilestone: () -> Unit = {},
    onRemoveMilestone: (Milestone) -> Unit = {}
) {


    Column(
        modifier = Modifier
            .fillMaxSize()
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
                    append("These parameters are common among users.")
                }
            },
            modifier = Modifier.padding(horizontal = 8.dp),
            fontFamily = LocalFontFamily.current
        )

        KpiInput(
            modifier = Modifier.padding(horizontal = 8.dp),
            title = "Add Milestone",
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
                milestones?.forEach {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .padding(4.dp)
                            .clickable {
                                onRemoveMilestone(it)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                val formattedDate =
                                    it.deadLine
                                withStyle(
                                    SpanStyle(
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                ) {
                                    append(formattedDate.substring(0, 2))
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
            shadow = 3
        )


    }
}


@Preview
@Composable
private fun FillKpiScreenPrev() {
    FillKpiScreen()
}