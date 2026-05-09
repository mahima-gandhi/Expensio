package com.example.expensio.di

import android.content.Context
import androidx.room.Room
import com.example.expensio.data.local.ExpenseDatabase
import com.example.expensio.data.local.ExpenseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) : ExpenseDatabase{
        return Room.databaseBuilder(
            context,
            ExpenseDatabase::class.java,
            "expense_db"
        ).build()
    }

    @Provides
    fun provideDao(db: ExpenseDatabase): ExpenseDao {
    return db.expenseDao()
    }
}