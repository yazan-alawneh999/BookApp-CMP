package com.codingwithyazan.book_app.presentation.ui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.settings
import com.codingwithyazan.book_app.domain.core.UIComponent
import com.codingwithyazan.book_app.presentation.ui.nav_graph.SharedEvent
import com.codingwithyazan.book_app.presentation.ui.nav_graph.SharedState
import com.codingwithyazan.book_app.presentation.ui.settings.components.DarkModeSelectionDialog
import com.codingwithyazan.book_app.presentation.ui.settings.components.Settings
import com.codingwithyazan.book_app.presentation.ui.settings.components.SettingsRow
import kotlinx.coroutines.flow.Flow
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: SharedState,
    events: (SharedEvent) -> Unit,
    errors: Flow<UIComponent>,
    ) {
    val settings =  remember {
        Settings.entries.toList()
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(Res.string.settings)) }
            )
        }
    ) {

    Column (
        modifier = Modifier.fillMaxSize()
            .padding(it)
            .verticalScroll(rememberScrollState())

    ){
        settings.forEach { setting ->
            SettingsRow(setting.toSettingsRowType() ,
                onClick = {
                    when(setting){
                        Settings.DarkMode -> events(SharedEvent.ShowDarkModeDialog(true))
                    }

                })
        }

        if(state.showDarkModeDialog){
            DarkModeSelectionDialog(
                currentSelection = state.selectedDarkMode,
                onOptionSelected = { events(SharedEvent.SetDarkMode(it)) },
                onDismiss = { events(SharedEvent.CancelDarkModeDialog) },
                onApply = { events(SharedEvent.ApplyDarkMode) }

            )

        }

    }
    }
}