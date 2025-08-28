package com.codingwithyazan.book_app.domain.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class BookEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val image : String,
    val title : String,
    val summary : String,
    val isFavorite : Boolean,
    val category : String,
    val tags : List<String>,
    val author : String,
){

}
