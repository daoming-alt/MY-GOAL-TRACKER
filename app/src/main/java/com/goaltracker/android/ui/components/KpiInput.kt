package com.goaltracker.android.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.goaltracker.android.LocalFontFamily
import com.vsnappy1.datepicker.DatePicker
import timber.log.Timber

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
) {
    val datePickerIsVisible = remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 3.dp,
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
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = LocalFontFamily.current
                    )
                )

                TextButton(onClick = onAddMilestone) {
                    Text(
                        text = "Save",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = LocalFontFamily.current
                        )
                    )
                }
            }

            TextField(
                value = name,
                onValueChange = onActionUpdate,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                    },
                shape = RoundedCornerShape(16.dp),
                placeholder = {
                    Text(
                        text = "Action",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LocalFontFamily.current)
                    )
                },
                colors = TextFieldDefaults.colors(
                    errorIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.LightGray,
                    unfocusedContainerColor = Color.LightGray,
                ),
            )

            TextField(
                value = deadline,
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        datePickerIsVisible.value = !datePickerIsVisible.value
                    },
                shape = RoundedCornerShape(16.dp),
                placeholder = {
                    Text(
                        text = "Deadline",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LocalFontFamily.current)
                    )
                },
                colors = TextFieldDefaults.colors(
                    errorIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.LightGray,
                    unfocusedContainerColor = Color.LightGray,
                ),
                enabled = false,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = null
                    )
                }
            )

            TextField(
                value = description,
                minLines = 3,
                onValueChange = onDescriptionUpdate,
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                placeholder = {
                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LocalFontFamily.current)
                    )
                },
                colors = TextFieldDefaults.colors(
                    errorIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.LightGray,
                    unfocusedContainerColor = Color.LightGray,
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
                    color = Color(0xFFF3F3F4),
                    shape = RoundedCornerShape(12.dp)
                ),
            properties = DialogProperties()
        ) {
            DatePicker(
                modifier = Modifier.padding(6.dp),
                onDateSelected = { year, month, day ->
                    Timber.d("$day/$month/$year")
                    onDeadlineUpdate("$day/$month/$year")
//                                            datePickerIsVisible.value = !datePickerIsVisible.value
                },
            )
        }
    }

}