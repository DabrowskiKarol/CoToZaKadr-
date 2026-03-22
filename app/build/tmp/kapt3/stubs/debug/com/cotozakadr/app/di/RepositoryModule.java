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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015H\'J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\'\u00a8\u0006\u0019"}, d2 = {"Lcom/cotozakadr/app/di/RepositoryModule;", "", "()V", "bindAuthRepository", "Lcom/cotozakadr/app/domain/repository/AuthRepository;", "impl", "Lcom/cotozakadr/app/data/repository/MockAuthRepository;", "bindCategoryRepository", "Lcom/cotozakadr/app/domain/repository/CategoryRepository;", "Lcom/cotozakadr/app/data/repository/CategoryRepositoryImpl;", "bindChallengeRepository", "Lcom/cotozakadr/app/domain/repository/ChallengeRepository;", "Lcom/cotozakadr/app/data/repository/ChallengeRepositoryImpl;", "bindFriendsRepository", "Lcom/cotozakadr/app/domain/repository/FriendsRepository;", "Lcom/cotozakadr/app/data/repository/FriendsRepositoryImpl;", "bindLeaderboardRepository", "Lcom/cotozakadr/app/domain/repository/LeaderboardRepository;", "Lcom/cotozakadr/app/data/repository/LeaderboardRepositoryImpl;", "bindPremiumRepository", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "Lcom/cotozakadr/app/data/repository/PremiumRepositoryImpl;", "bindSettingsRepository", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "Lcom/cotozakadr/app/data/repository/SettingsRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.ChallengeRepository bindChallengeRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.ChallengeRepositoryImpl impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.CategoryRepository bindCategoryRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.CategoryRepositoryImpl impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.LeaderboardRepository bindLeaderboardRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.LeaderboardRepositoryImpl impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.FriendsRepository bindFriendsRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.FriendsRepositoryImpl impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.MockAuthRepository impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.SettingsRepository bindSettingsRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.SettingsRepositoryImpl impl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.domain.repository.PremiumRepository bindPremiumRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.repository.PremiumRepositoryImpl impl);
}