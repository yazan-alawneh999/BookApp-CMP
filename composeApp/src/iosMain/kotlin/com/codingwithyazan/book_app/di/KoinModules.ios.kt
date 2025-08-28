package com.codingwithyazan.book_app.di

import com.codingwithyazan.book_app.database.getDatabaseBuilder
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val platformModule = module {
single {
    getDatabaseBuilder()
}
}