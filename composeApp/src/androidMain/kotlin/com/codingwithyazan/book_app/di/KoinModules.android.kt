package com.codingwithyazan.book_app.di

import com.codingwithyazan.book_app.data.local.database.getDatabaseBuilder
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.dsl.module

actual val platformModule = module {
    single {
        getDatabaseBuilder(get())
    }
    single<HttpClientEngine> { OkHttp.create() }
}