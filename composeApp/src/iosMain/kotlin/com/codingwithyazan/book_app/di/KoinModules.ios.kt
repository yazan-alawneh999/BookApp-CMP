package com.codingwithyazan.book_app.di

import com.codingwithyazan.book_app.data.local.database.getDatabaseBuilder
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.koin.dsl.module

actual val platformModule = module {
    single {
        getDatabaseBuilder()

    }
    single<HttpClientEngine> { Darwin.create() }
}