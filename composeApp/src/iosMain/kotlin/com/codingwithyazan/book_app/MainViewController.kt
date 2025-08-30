package com.codingwithyazan.book_app

import androidx.compose.ui.window.ComposeUIViewController
import com.codingwithyazan.book_app.data.local.datastore.PlatformContext
import com.codingwithyazan.book_app.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin(
            context = PlatformContext()
        )
    }
) { App() }