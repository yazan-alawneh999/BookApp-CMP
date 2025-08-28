package com.codingwithyazan.book_app.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.codingwithyazan.book_app.data.database.BookDatabase

fun getDatabaseBuilder(context : Context) : RoomDatabase.Builder<BookDatabase> {
    val dbFile = context.getDatabasePath("book.db")
 return Room.databaseBuilder<BookDatabase>(
     context,
     name = dbFile.absolutePath
 )
}