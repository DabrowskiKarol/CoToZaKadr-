package com.cotozakadr.app.domain.repository;

import com.cotozakadr.app.domain.model.Category;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\bH&\u00a8\u0006\n"}, d2 = {"Lcom/cotozakadr/app/domain/repository/CategoryRepository;", "", "getCategory", "Lcom/cotozakadr/app/domain/model/Category;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCategories", "Lkotlinx/coroutines/flow/Flow;", "", "app_debug"})
public abstract interface CategoryRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.cotozakadr.app.domain.model.Category>> observeCategories();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.cotozakadr.app.domain.model.Category> $completion);
}