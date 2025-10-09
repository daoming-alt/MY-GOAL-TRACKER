package com.goaltracker.android.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import com.goaltracker.android.LocalFontFamily


@Composable
fun SettingRowItem(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    leading: (@Composable () -> Unit)? = {},
    trailing: (@Composable () -> Unit)? = {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null
        )
    },
    shape: Shape = RoundedCornerShape(0.dp),
    shadow: Int = 0,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    centerTitle: Boolean = false,
    title: AnnotatedString = buildAnnotatedString { append(LoremIpsum(2).values.joinToString()) },
) {

    Surface(
        modifier = modifier,
        color = color,
        contentColor = contentColor,
        onClick = onClick,
        shadowElevation = shadow.dp,
        shape = shape
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            leading?.let {
                it.invoke()
                Spacer(Modifier.padding(6.dp))
            }



            Text(
                text = title,
                modifier = Modifier.weight(1f),
                fontFamily = LocalFontFamily.current,
                style = MaterialTheme.typography.titleMedium,
                textAlign = if (centerTitle) TextAlign.Center else TextAlign.Start
            )
            trailing?.invoke()
        }
    }

}

@Preview
@Composable
private fun SettingRowItemPrev() {
    SettingRowItem()
}