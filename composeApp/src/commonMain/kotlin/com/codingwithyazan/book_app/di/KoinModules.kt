package com.codingwithyazan.book_app.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.codingwithyazan.book_app.data.local.database.getBookDatabase
import com.codingwithyazan.book_app.data.local.datastore.PlatformContext
import com.codingwithyazan.book_app.data.local.datastore.createDataStore
import com.codingwithyazan.book_app.data.local.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.data.remote.network.HttpClientFactory
import com.codingwithyazan.book_app.data.repository.SettingsRepositoryImpl
import com.codingwithyazan.book_app.data.usecases.AddBookUseCase
import com.codingwithyazan.book_app.data.usecases.DeleteBookUseCase
import com.codingwithyazan.book_app.data.usecases.GetAllBooksFavourtSortedUseCase
import com.codingwithyazan.book_app.data.usecases.GetAllBooksUseCase
import com.codingwithyazan.book_app.data.usecases.GetBookByIdUseCase
import com.codingwithyazan.book_app.data.usecases.SetFavouritBookUseCase
import com.codingwithyazan.book_app.data.usecases.UpdateBookUseCase
import com.codingwithyazan.book_app.domain.repository.BookRepository
import com.codingwithyazan.book_app.domain.repository.SettingsRepository
import com.codingwithyazan.book_app.presentation.ui.nav_graph.SharedViewModel
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookViewModel
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeViewModel
import io.ktor.client.HttpClient
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module


fun sharedModule(context: PlatformContext) = module {
    single { getBookDatabase(get()) }

    singleOf(::BookRepositoryImpl).bind(BookRepository::class)

    // UseCases
    factoryOf(::GetAllBooksUseCase)
    factoryOf(::AddBookUseCase)
    factoryOf(::UpdateBookUseCase)
    factoryOf(::DeleteBookUseCase)
    factoryOf(::GetAllBooksFavourtSortedUseCase)
    factoryOf(::SetFavouritBookUseCase)
    factoryOf(::GetBookByIdUseCase)

    // ViewModels
    viewModelOf(::HomeViewModel)
    viewModelOf(::AddBookViewModel)
    viewModelOf(::SharedViewModel)


    single<DataStore<Preferences>> { createDataStore(context = context) }
    singleOf(::SettingsRepositoryImpl).bind(SettingsRepository::class)

    single<HttpClient> { HttpClientFactory.create(get()) }

}


fun initKoin(context: PlatformContext, config: (KoinApplication.() -> Unit)? = null) {
    startKoin {
        config?.invoke(this)
        modules(platformModule, sharedModule(context = context))
    }
}