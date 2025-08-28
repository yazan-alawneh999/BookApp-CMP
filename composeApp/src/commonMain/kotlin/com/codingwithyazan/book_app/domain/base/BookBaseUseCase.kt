package com.codingwithyazan.book_app.domain.base

import com.codingwithyazan.book_app.domain.core.BaseUseCase
import com.codingwithyazan.book_app.domain.repository.BookRepository

abstract  class BookBaseUseCase<Params,Result>(protected val bookRepository: BookRepository)  : BaseUseCase<Params, Result>()