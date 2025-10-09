package com.goaltracker.android.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.R
import com.goaltracker.android.domain.model.Milestone
import com.goaltracker.android.ui.components.FillKpiScreen
import com.goaltracker.android.ui.components.TrackerAppBar
import com.goaltracker.android.ui.state.AddGoalScreenUiState
import com.goaltracker.android.ui.components.SettingRowItem
import com.goaltracker.android.ui.theme.dancingScript
import com.vsnappy1.datepicker.DatePicker
import com.vsnappy1.datepicker.ui.model.DatePickerConfiguration
import kotlinx.coroutines.launch
import timber.log.Timber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGoal(
    onBack: () -> Unit = {},
    uiState: AddGoalScreenUiState = AddGoalScreenUiState(),
    onNameChange: (String) -> Unit = {},
    onDeadlineChange: (String) -> Unit = {},
    onMilestoneTitleChange: (String) -> Unit = {},
    onMilestoneDescriptionChange: (String) -> Unit = {},
    onMilestoneDeadlineChange: (String) -> Unit = {},
    addMilestone: () -> Unit = {},
    removeMilestone: (Int) -> Unit = {},
    saveGoal: () -> Unit = {}
) {

    val pagerState = rememberPagerState { 2 }
    val titles = listOf(
        "Track a goal",
        "Set KPIs",
    )
    val coroutineScope = rememberCoroutineScope()


    Scaffold(
        topBar = {
            Surface(
                shadowElevation = 3.dp
            ) {
                TrackerAppBar(
                    title = buildAnnotatedString {
                        append(titles[pagerState.currentPage])
                    },
                    centerTitle = true,
                    navIcon = {
                        IconButton(onClick = {
                            if (pagerState.canScrollBackward)
                                coroutineScope.launch { pagerState.animateScrollToPage(pagerState.currentPage.dec()) }
                            else
                                onBack()
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = null
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = saveGoal) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        }
    ) { pd ->

        HorizontalPager(
            state = pagerState,
            userScrollEnabled = false,
            modifier = Modifier
                .fillMaxSize()
                .padding(pd),
        ) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (pagerState.currentPage) {
                    0 -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        val focusManager = LocalFocusManager.current

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceAround,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        ) {

                            TextField(
                                value = uiState.name,
                                onValueChange = onNameChange,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 24.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedIndicatorColor = Color.Transparent,
                                    errorIndicatorColor = Color.Transparent,
                                    disabledIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    focusedContainerColor = Color.Transparent,
                                    errorContainerColor = Color.Transparent,
                                    disabledContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedTextColor = Color.LightGray,
                                    unfocusedTextColor = Color.DarkGray,
                                    errorTextColor = Color.Red,
                                ),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                keyboardActions = KeyboardActions(onDone = {
                                    focusManager.clearFocus(true)
                                }),
                                textStyle = MaterialTheme.typography.displayMedium.copy(
                                    fontFamily = LocalFontFamily.current,
                                    textAlign = TextAlign.Center
                                ),
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.name_your_goal),
                                        style = MaterialTheme.typography.displayMedium.copy(
                                            textAlign = TextAlign.Center,
                                            color = Color.LightGray,
                                            fontStyle = FontStyle.Italic,
                                            fontFamily = dancingScript
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            )

                            Spacer(Modifier.padding(16.dp))

                            Text(
                                text = "Deadline",
                                style = MaterialTheme.typography.displaySmall.copy(
                                    fontFamily = LocalFontFamily.current,
                                    textDecoration = TextDecoration.Underline
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )

                            DatePicker(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(6.dp)
                                    .border(
                                        border = BorderStroke(
                                            width = 1.dp,
                                            color = Color.LightGray
                                        ), shape = RoundedCornerShape(12.dp)
                                    )
                                    .padding(14.dp),
                                onDateSelected = { year, month, day ->
                                    Timber.d("$day/$month/$year")
                                    onDeadlineChange("$day/$month/$year")
//                                            datePickerIsVisible.value = !datePickerIsVisible.value
                                },
                                configuration = DatePickerConfiguration.Builder().apply {
                                    selectedDateBackgroundColor(Color(0xFFF1D302))
                                    this.headerHeight(60.dp)
                                    selectedDateBackgroundShape(RoundedCornerShape(12.dp))
                                    selectedMonthYearScaleFactor(1.2f)
                                    selectedMonthYearAreaColor(Color(0xFFF1D302))
                                    selectedDateTextStyle(
                                        TextStyle(
                                            fontFamily = dancingScript,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }.build(),

                                )

                            Spacer(Modifier.padding(24.dp))

                            SettingRowItem(
                                title = buildAnnotatedString { append(stringResource(R.string.proceed)) },
                                trailing = null,
                                onClick = {
                                    coroutineScope.launch {
                                        pagerState.animateScrollToPage(pagerState.currentPage.inc())
                                    }
                                },
                                centerTitle = true,
                                shape = RoundedCornerShape(50),
                                shadow = 3,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )

                        }


                    }

                    1 -> {

                        FillKpiScreen(
                            milestones = uiState.milestones,
                            onActionUpdate = onMilestoneTitleChange,
                            onDescriptionUpdate = onMilestoneDescriptionChange,
                            onDeadLineUpdate = onMilestoneDeadlineChange,
                            onSaveMilestone = addMilestone,
                            uiState = uiState,
                            onRemoveMilestone = removeMilestone,
                            onSave = {
                                saveGoal()
                                onBack()
                            }
                        )

                    }
                }
            }

        }

    }

}

@Preview(
    showSystemUi = true
)
@Composable
private fun AddGoalPrev() {
    val state = remember { mutableStateOf<AddGoalScreenUiState>(AddGoalScreenUiState()) }
    AddGoal(
        onBack = {},
        uiState = state.value,
        onNameChange = { state.value = state.value.copy(name = it) }
    )
}