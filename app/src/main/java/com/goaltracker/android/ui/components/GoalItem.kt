package com.goaltracker.android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.ui.theme.appOrange
import com.goaltracker.android.util.DateUtils.toFormattedDate

@Composable
fun GoalItem(
    modifier: Modifier = Modifier,
    extras: List<String> = listOf(LoremIpsum(2).values.joinToString()),
    name: String = LoremIpsum(3).values.joinToString(),
    createdOn: String? = System.currentTimeMillis().toFormattedDate(),
    supportText: @Composable (() -> Unit)? = {
        createdOn?.let {
            Text(
                text = buildAnnotatedString {
                    append("Created On : ")
                    append(createdOn)
                },
                modifier = Modifier.padding(top = 6.dp),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = LocalFontFamily.current,
                    fontWeight = FontWeight.Light
                )
            )
        }
    },
    accentColor: Color = appOrange
) {

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(4.dp)
        ,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 2.dp
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(12.dp)
        ) {

            Spacer(
                modifier = Modifier
                    .width(8.dp)
                    .heightIn(min = 50.dp)
                    .height(IntrinsicSize.Min)
                    .background(
                        color = appOrange,
                        shape = RoundedCornerShape(
                            50
                        )
                    )
                    .padding(8.dp)
            )


            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = LocalFontFamily.current,
                        fontWeight = FontWeight.SemiBold
                    )
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                supportText?.invoke()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    extras.forEach {
                        Surface(
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.padding(vertical = 6.dp),
                            color = accentColor.copy(0.35f)
                        ) {
                            Row(
                                modifier = Modifier
//                                    .fillMaxWidth()
                                    .padding(4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {

                                Box(
                                    modifier = Modifier
                                        .size(15.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = accentColor
                                        )
                                )

                                Text(
                                    text = buildAnnotatedString {
                                        append(it)
                                    },
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = LocalFontFamily.current,
                                        fontWeight = FontWeight.Light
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
private fun GoalItemPrev() {
    GoalItem()
}