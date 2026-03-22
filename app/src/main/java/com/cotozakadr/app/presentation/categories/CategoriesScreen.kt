package com.cotozakadr.app.presentation.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.R
import com.cotozakadr.app.presentation.components.CategoryCard
import com.cotozakadr.app.presentation.components.CinematicTopAppBar
import com.cotozakadr.app.presentation.components.PremiumBanner
import com.cotozakadr.app.presentation.descriptionRes
import com.cotozakadr.app.presentation.titleRes

@Composable
fun CategoriesScreen(
    onCategoryClick: (String) -> Unit,
    viewModel: CategoriesViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CinematicTopAppBar(titleRes = R.string.categories) }
        item { Text(text = stringResource(R.string.categories_subtitle), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)) }
        if (!state.isPremium) item { PremiumBanner() }
        items(state.categories) { category ->
            CategoryCard(
                category = category,
                isLocked = category.isPremium && !state.isPremium,
                title = stringResource(category.code.titleRes()),
                subtitle = stringResource(category.code.descriptionRes()),
                onClick = { onCategoryClick(category.id) },
            )
        }
    }
}

@Composable
fun CategoryDetailsScreen(
    onBack: () -> Unit,
    viewModel: CategoryDetailsViewModel = hiltViewModel(),
) {
    val category by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CinematicTopAppBar(titleRes = R.string.category_details_title) }
        item { Text(text = category?.let { stringResource(it.code.titleRes()) } ?: stringResource(R.string.loading)) }
        item { Text(text = category?.let { stringResource(it.code.descriptionRes()) } ?: stringResource(R.string.category_details_placeholder), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)) }
    }
}
