package com.example.expensio.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: ExpenseEntity)

    @Delete
    suspend fun deleteExpense(expense : ExpenseEntity)

    @Update
    suspend fun updateExpense(expense: ExpenseEntity)


//    Room observes DB table
//    When data changes → triggers emission
//    Flow emits new list
//    ViewModel collects → UI updates
//    👉 No polling, no manual refresh

    @Query("Select * FROM expenses ORDER BY date DESC")
     fun getExpense() : Flow<List<ExpenseEntity>>
}