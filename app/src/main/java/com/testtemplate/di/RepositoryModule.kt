package com.testtemplate.di

import com.testtemplate.data.datasource.repository.Repository
import com.testtemplate.data.datasource.repository.RepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    fun bindRepository(offlineFirstRepositoryImpl: RepositoryImpl): Repository
}