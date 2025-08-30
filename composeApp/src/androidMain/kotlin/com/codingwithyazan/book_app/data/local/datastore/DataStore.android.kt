package com.codingwithyazan.book_app.data.local.datastore

import android.content.Context

actual fun provideDataStoreFile(context: PlatformContext): String {
    require(context.context is Context, { "context must be a Context" })
   return context.context.filesDir.resolve(dataStoreFileName).absolutePath
}

actual class PlatformContext(val context: Context)