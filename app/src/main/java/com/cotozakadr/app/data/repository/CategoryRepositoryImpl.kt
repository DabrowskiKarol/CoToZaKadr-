package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.remote.FakeContentDataSource
import com.cotozakadr.app.domain.model.Category
import com.cotozakadr.app.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val fakeContentDataSource: FakeContentDataSource,
) : CategoryRepository {
    private val categories = fakeContentDataSource.categories()

    override fun observeCategories(): Flow<List<Category>> = flowOf(categories)

    override suspend fun getCategory(id: String): Category? = categories.firstOrNull { it.id == id }
}
