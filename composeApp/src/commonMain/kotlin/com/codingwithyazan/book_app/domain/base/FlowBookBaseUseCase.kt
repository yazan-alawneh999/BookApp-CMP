package com.codingwithyazan.book_app.domain.base

import com.codingwithyazan.book_app.domain.core.BaseUseCase
import com.codingwithyazan.book_app.domain.core.FlowUseCase
import com.codingwithyazan.book_app.domain.repository.BookRepository

abstract class FlowBookBaseUseCase<Params,Result>(protected val bookRepository: BookRepository)  : FlowUseCase<Params, Result>() {
}