package com.codingwithyazan.book_app

import android.app.Application
import com.codingwithyazan.book_app.data.local.datastore.PlatformContext
import com.codingwithyazan.book_app.di.initKoin
import org.koin.android.ext.koin.androidContext

class BookApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(context = PlatformContext(context = this@BookApplication)){
            androidContext(this@BookApplication)
        }
    }
}