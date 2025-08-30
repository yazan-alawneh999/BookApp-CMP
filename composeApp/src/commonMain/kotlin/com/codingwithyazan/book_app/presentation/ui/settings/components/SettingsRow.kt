package com.codingwithyazan.book_app.presentation.ui.settings.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brightness4
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.unit.dp
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.dark_mode
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun SettingsRow(
    settingsRowType: SettingsRowType,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .clickable(onClick = onClick)
            .fillMaxWidth()
            .padding(8.dp)
            .height(intrinsicSize = IntrinsicSize.Min),
        shape = MaterialTheme.shapes.small,
        tonalElevation = 4.dp,
        color = MaterialTheme.colorScheme.surface,
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp)
              ,
            verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(imageVector = settingsRowType.icon, contentDescription = null)
            Spacer(modifier = Modifier.size(8.dp))
            Text(text = stringResource(settingsRowType.title))
        }
    }


}

data class SettingsRowType(
    val icon: ImageVector,
    val title: StringResource,

)

enum class Settings {
    DarkMode;

    fun toSettingsRowType(): SettingsRowType {
        return when (this) {
            Settings.DarkMode -> SettingsRowType(
                icon = Icons.Filled.Brightness4,
                title =  Res.string.dark_mode,

            )
        }
    }
}