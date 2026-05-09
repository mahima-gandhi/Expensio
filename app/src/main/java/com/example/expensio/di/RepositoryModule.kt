package com.example.expensio.di

import com.example.expensio.domain.repository.ExpenseRepository
import com.example.expensio.data.repository.ExpenseRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {


   //“@Binds is more efficient than @Provides for interfaces because it avoids object creation overhead.”
    @Binds
    @Singleton
    abstract fun bindExpenseRepository(
        impl: ExpenseRepositoryImpl
    ): ExpenseRepository
}