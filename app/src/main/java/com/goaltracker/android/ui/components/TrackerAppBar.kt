package com.goaltracker.android.ui.components

import android.os.TransactionTooLargeException
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import com.goaltracker.android.LocalFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackerAppBar(
    modifier: Modifier = Modifier,
    isLarge: Boolean = false,
    centerTitle: Boolean = false,
    title: AnnotatedString = buildAnnotatedString { append(LoremIpsum(2).values.joinToString()) },
    navIcon: @Composable (() -> Unit)? = null,
    actions: @Composable (RowScope.() -> Unit)? = null,
) {

    if (isLarge)
        LargeTopAppBar(
            modifier = modifier,
            title = {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = LocalFontFamily.current
                    )
                )
            },
            actions = { actions?.invoke(this) },
            navigationIcon = {
                navIcon?.invoke()
            }
        )
    else
        if (centerTitle)
            CenterAlignedTopAppBar(
                modifier = modifier,
                title = {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = LocalFontFamily.current
                        )
                    )
                },
                actions = { actions?.invoke(this) },
                navigationIcon = {
                    navIcon?.invoke()
                }
            )
        else
            TopAppBar(
                modifier = modifier,
                title = {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = LocalFontFamily.current
                        )
                    )
                },
                actions = { actions?.invoke(this) },
                navigationIcon = {
                    navIcon?.invoke()
                }
            )

}

@Preview
@Composable
private fun TrackerAppBarPrev() {
    TrackerAppBar()
}