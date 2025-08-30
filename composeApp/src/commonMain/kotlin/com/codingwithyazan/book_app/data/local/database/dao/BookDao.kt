package com.codingwithyazan.book_app.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(bookEntity: BookEntity)

    @Update
    suspend fun updateBook(bookEntity: BookEntity)


    @Transaction
    @Query("SELECT * FROM BookEntity WHERE id = :id")
    suspend fun getBookById(id: Int): BookEntity


    @Transaction
    @Query("SELECT * FROM BookEntity Where id = :id")
    fun getBookByIdFlow(id: Int): Flow<BookEntity?>
    @Transaction
    @Query("SELECT * FROM BookEntity")
    fun readAllBooks(): Flow<List<BookEntity>>
    @Transaction
    @Query("SELECT * FROM BookEntity ORDER BY isFavorite DESC")
    fun readAllBooksSortedByFavoriteFlow(): Flow<List<BookEntity>>

    @Transaction
    @Query("Update BookEntity set isFavorite = :isFavorite where id = :id")
    suspend  fun setFavoriteBook(isFavorite: Boolean, id: Int)

    @Transaction
    @Query("Delete From BookEntity where  id = :id ")
   suspend  fun deleteBookById(id: Int)

}