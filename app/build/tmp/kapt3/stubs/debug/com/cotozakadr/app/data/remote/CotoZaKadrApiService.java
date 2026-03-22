package com.cotozakadr.app.data.remote;

import kotlinx.serialization.Serializable;
import retrofit2.http.GET;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/cotozakadr/app/data/remote/CotoZaKadrApiService;", "", "getDailyChallenge", "Lcom/cotozakadr/app/data/remote/EmptyPayload;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CotoZaKadrApiService {
    
    @retrofit2.http.GET(value = "challenge/daily")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyChallenge(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.cotozakadr.app.data.remote.EmptyPayload> $completion);
}