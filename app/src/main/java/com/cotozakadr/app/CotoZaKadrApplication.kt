package com.cotozakadr.app

import android.app.Application
import com.cotozakadr.app.core.localization.LocaleManager
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class CotoZaKadrApplication : Application() {

    @Inject
    lateinit var localeManager: LocaleManager

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch {
            localeManager.applyStoredLanguage()
        }
    }
}
