package com.goaltracker.android.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.util.SettingRowItem

@Composable
fun OnBoardingScreen(
    onAddGoal: () -> Unit = {},
    onViewMyGoals: () -> Unit = {},
) {

    Scaffold { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ){

                Text(
                    text = buildAnnotatedString {
                        append(
                            "Start\n" +
                                    "Tracking\n" +
                                    "Your\n" +
                                    "Goals"
                        )
                    },
                    style = MaterialTheme.typography.displaySmall.copy(
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.W900,
                        fontFamily = LocalFontFamily.current
                    )
                )

                Spacer(Modifier.padding(16.dp))

                SettingRowItem(
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.padding(horizontal = 32.dp),
                    centerTitle = true,
                    onClick = onAddGoal,
                    title = buildAnnotatedString { append("ADD GOALS") },
                    shadow = 3
                )

                Spacer(Modifier.padding(8.dp))

                SettingRowItem(
                    onClick = onViewMyGoals,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.padding(horizontal = 32.dp),
                    title = buildAnnotatedString { append("MY GOALS") },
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