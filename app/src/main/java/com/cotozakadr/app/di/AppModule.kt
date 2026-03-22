package com.cotozakadr.app.di

import android.content.Context
import androidx.room.Room
import com.cotozakadr.app.data.local.CotoZaKadrDatabase
import com.cotozakadr.app.data.local.dao.ChallengeDao
import com.cotozakadr.app.data.local.dao.GuessAttemptDao
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao
import com.cotozakadr.app.data.remote.CotoZaKadrApiService
import com.cotozakadr.app.data.repository.CategoryRepositoryImpl
import com.cotozakadr.app.data.repository.ChallengeRepositoryImpl
import com.cotozakadr.app.data.repository.FriendsRepositoryImpl
import com.cotozakadr.app.data.repository.LeaderboardRepositoryImpl
import com.cotozakadr.app.data.repository.MockAuthRepository
import com.cotozakadr.app.data.repository.PremiumRepositoryImpl
import com.cotozakadr.app.data.repository.SettingsRepositoryImpl
import com.cotozakadr.app.domain.repository.AuthRepository
import com.cotozakadr.app.domain.repository.CategoryRepository
import com.cotozakadr.app.domain.repository.ChallengeRepository
import com.cotozakadr.app.domain.repository.FriendsRepository
import com.cotozakadr.app.domain.repository.LeaderboardRepository
import com.cotozakadr.app.domain.repository.PremiumRepository
import com.cotozakadr.app.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
    @Binds abstract fun bindLeaderboardRepository(impl: LeaderboardRepositoryImpl): LeaderboardRepository
    @Binds abstract fun bindFriendsRepository(impl: FriendsRepositoryImpl): FriendsRepository
    @Binds abstract fun bindAuthRepository(impl: MockAuthRepository): AuthRepository
    @Binds abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
    @Binds abstract fun bindPremiumRepository(impl: PremiumRepositoryImpl): PremiumRepository
}

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CotoZaKadrDatabase = Room.databaseBuilder(
        context,
        CotoZaKadrDatabase::class.java,
        "cotozakadr.db",
    ).fallbackToDestructiveMigration().build()

    @Provides fun provideChallengeDao(db: CotoZaKadrDatabase): ChallengeDao = db.challengeDao()
    @Provides fun providePlayedChallengeDao(db: CotoZaKadrDatabase): PlayedChallengeDao = db.playedChallengeDao()
    @Provides fun provideGuessAttemptDao(db: CotoZaKadrDatabase): GuessAttemptDao = db.guessAttemptDao()

    @Provides
    @Singleton
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC })
        .build()

    @Provides
    @Singleton
    fun provideApiService(okHttpClient: OkHttpClient, json: Json): CotoZaKadrApiService = Retrofit.Builder()
        .baseUrl("https://example.com/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(CotoZaKadrApiService::class.java)
}
