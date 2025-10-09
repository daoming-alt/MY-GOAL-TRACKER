package com.goaltracker.android.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.domain.dto.GoalEntityDto
import com.goaltracker.android.ui.components.GoalItem
import com.goaltracker.android.ui.components.TrackerAppBar
import com.goaltracker.android.util.DateUtils
import com.goaltracker.android.util.DateUtils.toFormattedDate


data class MyGoalsScreenUiState(
    val myGoals: List<GoalEntityDto> = emptyList(),
)


@Composable
fun MyGoals(
    uiState: MyGoalsScreenUiState = MyGoalsScreenUiState(),
    onBack: () -> Unit = {}
) {
    val tabs = listOf(
        "My Goals",
        "Calendar"
    )
    val currentTab = remember { mutableIntStateOf(0) }


    Scaffold(
        topBar = {
            TrackerAppBar(
                title = buildAnnotatedString { append("My Goals") },
                centerTitle = true,
                navIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                actions = {

                }
            )
        }
    ) { paddingValues ->

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalAlignment = Alignment.CenterVertically,

            ) {

            Column(
                modifier = Modifier
                    .weight(0.20f)
                    .fillMaxHeight()
                    .background(color = Color(0xFF91171F)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceAround
            ) {

                tabs.forEachIndexed { index, string ->
                    val color = animateColorAsState(
                        if (index == currentTab.intValue)
                            Color.DarkGray
                        else
                            Color.LightGray
                    )
                    Text(
                        text = string,
                        color = color.value,
                        modifier = Modifier
                            .rotate(-90f)
                            .clickable { currentTab.intValue = index },
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontFamily = LocalFontFamily.current,
                            fontWeight = if (currentTab.intValue == index) FontWeight.SemiBold else FontWeight.Light
                        )
                    )
                }


            }


            AnimatedContent(
                targetState = currentTab.intValue,
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
            ) {
                when (it) {
                    0 -> {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(uiState.myGoals) {
                                GoalItem(
                                    modifier = Modifier.padding(6.dp),
                                    name = it.name,
                                    extras = "Milestones ${it.milestones?.size ?: 0}",
                                    createdOn = it.updatedOn,
                                )
                            }
                        }
                    }

                    1 -> {

                        val lastFiveDays = DateUtils.getLastFiveDays().map {
                            it.toFormattedDate(
                                DateUtils.FORMAT_DAY_MONTH
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                lastFiveDays.forEach {
                                    val split = it.split(' ')
                                    Text(
                                        text = buildAnnotatedString {
                                            withStyle(
                                                SpanStyle(
                                                    fontSize = 16.sp,
                                                    fontWeight = FontWeight.Light
                                                )
                                            ) {
                                                append(split[0])
                                            }

                                            append('\n')

                                            withStyle(
                                                SpanStyle(
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            ) {
                                                append(split[1])
                                            }
                                        },
                                        fontFamily = LocalFontFamily.current,
                                        modifier = Modifier
                                            .background(
                                                shape = RoundedCornerShape(50),
                                                color = Color.Magenta
                                            )
                                            .padding(
                                                vertical = 8.dp,
                                                horizontal = 4.dp
                                            ),
                                        textAlign = TextAlign.Center
                                    )
                                }

                            }
                        }
                    }
                }
            }

        }

    }

}

@Preview
@Composable
private fun MyGoalsPrev() {
    MyGoals()
}