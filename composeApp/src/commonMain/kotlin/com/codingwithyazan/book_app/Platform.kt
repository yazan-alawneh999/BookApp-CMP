package com.codingwithyazan.book_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform