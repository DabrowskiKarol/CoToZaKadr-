package com.cotozakadr.app.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.R
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.presentation.components.LanguagePickerItem
import com.cotozakadr.app.presentation.labelRes

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.background, MaterialTheme.colorScheme.surface)))
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(text = stringResource(R.string.onboarding_eyebrow), color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(16.dp))
            Text(text = stringResource(R.string.onboarding_title), style = MaterialTheme.typography.displayLarge)
            Spacer(Modifier.height(12.dp))
            Text(text = stringResource(R.string.onboarding_body), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.78f))
            Spacer(Modifier.height(28.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = stringResource(R.string.select_language), style = MaterialTheme.typography.titleLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { language ->
                            LanguagePickerItem(
                                label = stringResource(language.labelRes()),
                                selected = state.selectedLanguage == language,
                                onClick = { viewModel.selectLanguage(language) },
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(28.dp))
            Button(onClick = { viewModel.completeOnboarding(signIn = true, onCompleted = onFinished) }, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(R.string.sign_in_google))
            }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { viewModel.completeOnboarding(signIn = false, onCompleted = onFinished) }, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(R.string.sign_in_later))
            }
        }
    }
}
