package com.codingwithyazan.book_app.di

import com.codingwithyazan.book_app.data.database.getBookDatabase
import com.codingwithyazan.book_app.data.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.data.usecases.AddBookUseCase
import com.codingwithyazan.book_app.data.usecases.DeleteBookUseCase
import com.codingwithyazan.book_app.data.usecases.GetAllBooksFavourtSortedUseCase
import com.codingwithyazan.book_app.data.usecases.GetAllBooksUseCase
import com.codingwithyazan.book_app.data.usecases.GetBookByIdFlowUseCase
import com.codingwithyazan.book_app.data.usecases.GetBookByIdUseCase
import com.codingwithyazan.book_app.data.usecases.SetFavouritBookUseCase
import com.codingwithyazan.book_app.data.usecases.UpdateBookUseCase
import com.codingwithyazan.book_app.domain.repository.BookRepository
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookViewModel
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeViewModel
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module



val sharedModule = module {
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

}





fun initKoin(config  : (KoinApplication.()  -> Unit)? = null){
    startKoin {
        config?.invoke(this)
        modules(platformModule , sharedModule)
    }
}