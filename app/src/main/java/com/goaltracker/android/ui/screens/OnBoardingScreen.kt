package com.goaltracker.android.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.ui.components.SettingRowItem
import com.goaltracker.android.ui.theme.dancingScript
import com.goaltracker.android.util.Clock
import com.goaltracker.android.util.DateUtils
import com.goaltracker.android.util.DateUtils.toFormattedDate

@Composable
fun OnBoardingScreen(
    onAddGoal: () -> Unit = {},
    onViewMyGoals: () -> Unit = {},
) {

    val textMeasurer = rememberTextMeasurer()
    Scaffold(
//        containerColor = Color(0xFFFDFFFC)
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                Clock(
                    modifier = Modifier.drawWithCache {
                        onDrawBehind {
                            drawText(
                                textMeasurer = textMeasurer,
                                text = "Start\nTracking",
                                topLeft = Offset(size.width / 2, size.height / 2 + 32),
                                style = TextStyle(
                                    fontFamily = dancingScript,
                                    fontSize = 28.sp,
                                    color = Color(0xFFC1292E),
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    },
                    hourColor = Color(0xFF020100),
                    minuteColor = Color(0xFFF1D302),
                    secondColor = Color.Transparent
                )

                HorizontalDivider(
                    color = Color.White,
//                    thickness = 3.dp,
                    modifier = Modifier
                        .width(100.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(50)),
                )

                Spacer(Modifier.padding(16.dp))

                SettingRowItem(
                    shape = CircleShape,
                    modifier = Modifier.padding(horizontal = 32.dp),
                    centerTitle = true,
                    onClick = onAddGoal,
                    color = Color(0xFFF1D302),
                    title = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                fontSize = 24.sp,
                                fontFamily = LocalFontFamily.current,
                                fontWeight = FontWeight.W600,
                            )
                        ) {
                            append("Add Goals")
                        }
                    },
                    shadow = 3,
                    trailing = null
                )

                Spacer(Modifier.padding(8.dp))

                SettingRowItem(
                    onClick = onViewMyGoals,
                    shape = CircleShape,
                    color = Color(0xFF235789),
                    trailing = null,
                    modifier = Modifier
                        .padding(horizontal = 32.dp),
                    title = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                fontSize = 24.sp,
                                fontFamily = LocalFontFamily.current,
                                fontWeight = FontWeight.W600,
                            )
                        ) {
                            append("My Goals")
                        }
                    },
                    centerTitle = true
                )

            }


        }
    }

}

@Preview(
    showBackground = true
)
@Composable
private fun OnBoardingScreenPrev() {
    OnBoardingScreen()
}