package com.codingwithyazan.book_app.presentation.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.empty
import org.jetbrains.compose.resources.stringResource

@Composable
fun EmptyView() {
    Box(modifier = Modifier.fillMaxSize()) {
        Text(
            modifier = Modifier.align(Alignment.Center),
            text = stringResource( Res.string.empty)
        )
    }
}