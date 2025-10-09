package com.goaltracker.android.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.goaltracker.android.LocalFontFamily
import com.goaltracker.android.R
import com.goaltracker.android.ui.theme.dancingScript
import com.vsnappy1.datepicker.DatePicker
import com.vsnappy1.datepicker.data.model.DatePickerDate
import com.vsnappy1.datepicker.data.model.SelectionLimiter
import com.vsnappy1.datepicker.ui.model.DatePickerConfiguration
import timber.log.Timber

/**
 * Use to add KPI to a screen
 * @param datePickerMaxDate represents date limit. In pairs i.e. pair(2025, pair(10, 4)) representing
 * Year, Mont and Day respectively.
 * */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KpiInput(
    modifier: Modifier = Modifier,
    title: String = LoremIpsum(2).values.joinToString(),
    name: String = "",
    description: String = "",
    deadline: String = "",
    onAddMilestone: () -> Unit = {},
    onActionUpdate: (String) -> Unit = {},
    onDescriptionUpdate: (String) -> Unit = {},
    onDeadlineUpdate: (String) -> Unit = {},
    datePickerMaxDate: Pair<Int, Pair<Int, Int>>? = null
) {
    val datePickerIsVisible = remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 3.dp,
        color = Color(0xFFAEC3B0),
        contentColor = Color(0xFFEFF6E0)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title, style = MaterialTheme.typography.displaySmall.copy(
                        fontFamily = dancingScript,
                        textDecoration = TextDecoration.Underline
                    ),
                    modifier = Modifier.padding(8.dp)
                )

                IconButton(
                    onClick = onAddMilestone,
                    modifier = Modifier
                        .padding(14.dp)
                        .border(
                            shape = CircleShape,
                            width = 1.dp,
                            color = Color.White
                        )
                        .padding(6.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color(0xFF01161E).copy(0.65f)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                HorizontalDivider(
                    modifier = Modifier
                        .weight(1f)
//                        .width(100.dp)
//                        .align(Alignment.CenterHorizontally)
                        .background(color = Color(0xFFEFF6E0))
                )

                HorizontalDivider(
                    modifier = Modifier
                        .weight(1f)
//                        .width(100.dp)
//                        .align(Alignment.CenterHorizontally)
                        .background(color = Color(0xFFEFF6E0))
                )

            }

            OutlinedTextField(
                value = name,
                onValueChange = onActionUpdate,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {},
                shape = RoundedCornerShape(16.dp),
                placeholder = {
                    Text(
                        text = "Action",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LocalFontFamily.current)
                    )
                },
                textStyle = TextStyle(
                    color = Color(0xFFEFF6E0)
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFEFF6E0),
                    errorBorderColor = Color(0xFFB4656F),
                    disabledBorderColor = Color.DarkGray,
                    cursorColor = Color.Transparent,
                    focusedPlaceholderColor = Color(0xFFEFF6E0),
                    unfocusedPlaceholderColor = Color(0xFFEFF6E0),
//                    focusedBorderColor = Color(0xFF),
                ),
            )

            SettingRowItem(
                title = buildAnnotatedString {
                    append("Select deadline")
                    if (deadline.isNotEmpty()) {
                        append("\n")
                        append(deadline)
                    }
                }, onClick = { datePickerIsVisible.value = true }, trailing = {
                    Icon(
                        imageVector = Icons.Rounded.DateRange, contentDescription = null
                    )
                }, shape = RoundedCornerShape(6.dp), shadow = 0
            )

            TextField(
                value = description,
                minLines = 3,
                onValueChange = onDescriptionUpdate,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.notes),
                        color = Color(0xFFEFF6E0),
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LocalFontFamily.current)
                    )
                },
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color(0xFFC7F2A7),
                    focusedIndicatorColor = Color.Yellow,
                    disabledIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedPlaceholderColor = Color(0xFFEFF6E0),
                    unfocusedPlaceholderColor = Color(0xFFEFF6E0),

                    ),
            )


        }

    }

    AnimatedVisibility(datePickerIsVisible.value) {
        BasicAlertDialog(
            onDismissRequest = { datePickerIsVisible.value = false },
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .background(
                    color = Color(0xFFF3F3F4), shape = RoundedCornerShape(12.dp)
                ),
            properties = DialogProperties()
        ) {
            DatePicker(
                selectionLimiter = SelectionLimiter(
                    fromDate = datePickerMaxDate?.let {
                        DatePickerDate(
                            year = it.first, month = it.second.first, day = it.second.second
                        )
                    }),
                modifier = Modifier.padding(6.dp),
                onDateSelected = { year, month, day ->
                    Timber.d("$day/$month/$year")
                    onDeadlineUpdate("$day/$month/$year")
                },
            )
        }
    }

}