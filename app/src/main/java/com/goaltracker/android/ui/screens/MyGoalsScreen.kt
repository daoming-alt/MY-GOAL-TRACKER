package com.goaltracker.android.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animate
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
        "Milestones",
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
        },
        contentColor = Color(0xFFFF312E)
    ) { paddingValues ->

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalAlignment = Alignment.CenterVertically,
        ) {

            AnimatedContent(
                targetState = currentTab.intValue,
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
            ) {
                when (it) {
                    0 -> {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        ) {
                            items(uiState.myGoals) {
                                GoalItem(
                                    name = it.name,
                                    extras = listOf("Milestones ${it.milestones?.size ?: 0}"),
                                    createdOn = it.updatedOn,
                                )
                            }
                        }
                    }

                    1 -> {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        ) {
                            val milestones = uiState.myGoals.mapNotNull { it.milestones }.flatten()
                            items(milestones) {
                                GoalItem(
                                    name = it.name,
                                    extras = listOf("Goal #$it", "Deadline ${it.deadLine}"),
                                    supportText = {
                                        Text(
                                            text = it.description,
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontFamily = LocalFontFamily.current
                                            )
                                        )
                                    }
                                )
                            }
                        }
                    }

                    2 -> {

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

            Surface(
                shadowElevation = 3.dp,
                border = BorderStroke(
                    width = 1.dp,
                    color = Color(0xFFFF312E),
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier.padding(vertical = 24.dp, horizontal = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(0.15f)
                        .fillMaxHeight()
                        .background(color = Color(0xFFFF312E).copy(0.70f)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround
                ) {

                    tabs.forEachIndexed { index, string ->
                        val color = animateColorAsState(
                            if (index == currentTab.intValue)
                                Color.White
                            else
                                Color.LightGray
                        )
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .rotate(90f)
                                .padding(3.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {

                            Text(
                                text = string,
                                color = color.value,
                                modifier = Modifier
                                    .clickable { currentTab.intValue = index },
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = LocalFontFamily.current,
                                    fontWeight = if (currentTab.intValue == index) FontWeight.SemiBold else FontWeight.Light
                                )
                            )

                            AnimatedVisibility(index == currentTab.intValue) {
                                Spacer(
                                    modifier = Modifier
                                        .width(20.dp)
                                        .height(4.dp)
                                        .background(
                                            color = Color(0xFFFF312E),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                )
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