package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.model.Category;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\rH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/cotozakadr/app/data/repository/CategoryRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/CategoryRepository;", "fakeContentDataSource", "Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "(Lcom/cotozakadr/app/data/remote/FakeContentDataSource;)V", "categories", "", "Lcom/cotozakadr/app/domain/model/Category;", "getCategory", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCategories", "Lkotlinx/coroutines/flow/Flow;", "app_debug"})
public final class CategoryRepositoryImpl implements com.cotozakadr.app.domain.repository.CategoryRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.cotozakadr.app.domain.model.Category> categories = null;
    
    @javax.inject.Inject()
    public CategoryRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.cotozakadr.app.domain.model.Category>> observeCategories() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.cotozakadr.app.domain.model.Category> $completion) {
        return null;
    }
}