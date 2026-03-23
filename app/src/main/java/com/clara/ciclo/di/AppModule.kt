package com.clara.ciclo.di

import com.clara.ciclo.data.auth.SupabaseAuthService
import com.clara.ciclo.data.remote.SupabaseClientProvider
import com.clara.ciclo.data.repository.AuthRepositoryImpl
import com.clara.ciclo.data.repository.ItemRepositoryImpl
import com.clara.ciclo.domain.repository.AuthRepository
import com.clara.ciclo.domain.repository.ItemRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt dependency injection module.
 * Provides repository bindings and Supabase-related dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideSupabaseClientProvider(): SupabaseClientProvider {
        return SupabaseClientProvider()
    }

    @Provides
    @Singleton
    fun provideSupabaseAuthService(): SupabaseAuthService {
        return SupabaseAuthService()
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        authService: SupabaseAuthService
    ): AuthRepository {
        return AuthRepositoryImpl(authService)
    }

    @Provides
    @Singleton
    fun provideItemRepository(): ItemRepository {
        return ItemRepositoryImpl()
    }
}
