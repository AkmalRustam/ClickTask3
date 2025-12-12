package com.akmal.clicktask3.di

import com.akmal.clicktask3.data.local.source.LocalDataSource
import com.akmal.clicktask3.data.local.source.impl.LocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataSourceModule {

    @Binds
    @Singleton
    fun bindLocalDataSource(impl: LocalDataSourceImpl): LocalDataSource
}