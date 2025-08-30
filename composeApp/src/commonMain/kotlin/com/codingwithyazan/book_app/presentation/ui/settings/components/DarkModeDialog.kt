package com.codingwithyazan.book_app.presentation.ui.settings.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.*
import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import org.jetbrains.compose.resources.stringResource

@Composable
fun DarkModeSelectionDialog(
    currentSelection: DarkModeOption,
    onOptionSelected: (DarkModeOption) -> Unit,
    onDismiss: () -> Unit,
    onApply: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.select_dark_mode)) },
        text = {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOptionSelected(DarkModeOption.LIGHT) }
                        .padding(8.dp)
                ) {
                    RadioButton(
                        selected = currentSelection == DarkModeOption.LIGHT,
                        onClick = { onOptionSelected(DarkModeOption.LIGHT) }
                    )
                    Text("Light", modifier = Modifier.padding(start = 8.dp))
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOptionSelected(DarkModeOption.DARK) }
                        .padding(8.dp)
                ) {
                    RadioButton(
                        selected = currentSelection == DarkModeOption.DARK,
                        onClick = { onOptionSelected(DarkModeOption.DARK) }
                    )
                    Text("Dark", modifier = Modifier.padding(start = 8.dp))
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOptionSelected(DarkModeOption.SYSTEM_DEFAULT) }
                        .padding(8.dp)
                ) {
                    RadioButton(
                        selected = currentSelection == DarkModeOption.SYSTEM_DEFAULT,
                        onClick = { onOptionSelected(DarkModeOption.SYSTEM_DEFAULT) }
                    )
                    Text("System Default", modifier = Modifier.padding(start = 8.dp))
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onApply) {
                Text(stringResource(Res.string.apply))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.cancel))
            }
        }
    )
}