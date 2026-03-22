package com.cotozakadr.app.di;

import android.content.Context;
import androidx.room.Room;
import com.cotozakadr.app.data.local.CotoZaKadrDatabase;
import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.remote.CotoZaKadrApiService;
import com.cotozakadr.app.data.repository.CategoryRepositoryImpl;
import com.cotozakadr.app.data.repository.ChallengeRepositoryImpl;
import com.cotozakadr.app.data.repository.FriendsRepositoryImpl;
import com.cotozakadr.app.data.repository.LeaderboardRepositoryImpl;
import com.cotozakadr.app.data.repository.MockAuthRepository;
import com.cotozakadr.app.data.repository.PremiumRepositoryImpl;
import com.cotozakadr.app.data.repository.SettingsRepositoryImpl;
import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.repository.FriendsRepository;
import com.cotozakadr.app.domain.repository.LeaderboardRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0012\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\u0012\u001a\u00020\bH\u0007J\b\u0010\u0013\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0007\u00a8\u0006\u0016"}, d2 = {"Lcom/cotozakadr/app/di/AppModule;", "", "()V", "provideApiService", "Lcom/cotozakadr/app/data/remote/CotoZaKadrApiService;", "okHttpClient", "Lokhttp3/OkHttpClient;", "json", "Lkotlinx/serialization/json/Json;", "provideChallengeDao", "Lcom/cotozakadr/app/data/local/dao/ChallengeDao;", "db", "Lcom/cotozakadr/app/data/local/CotoZaKadrDatabase;", "provideDatabase", "context", "Landroid/content/Context;", "provideGuessAttemptDao", "Lcom/cotozakadr/app/data/local/dao/GuessAttemptDao;", "provideJson", "provideOkHttpClient", "providePlayedChallengeDao", "Lcom/cotozakadr/app/data/local/dao/PlayedChallengeDao;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.cotozakadr.app.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.data.local.CotoZaKadrDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.data.local.dao.ChallengeDao provideChallengeDao(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.CotoZaKadrDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.data.local.dao.PlayedChallengeDao providePlayedChallengeDao(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.CotoZaKadrDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.data.local.dao.GuessAttemptDao provideGuessAttemptDao(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.CotoZaKadrDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.serialization.json.Json provideJson() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.data.remote.CotoZaKadrApiService provideApiService(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient okHttpClient, @org.jetbrains.annotations.NotNull()
    kotlinx.serialization.json.Json json) {
        return null;
    }
}