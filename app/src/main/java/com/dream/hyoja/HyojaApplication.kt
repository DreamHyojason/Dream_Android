package com.dream.hyoja

import android.app.Application
import com.dream.hyoja.presentation.common.util.CafeCommonUi
import com.dream.hyoja.presentation.common.util.CommonUi
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class HyojaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        CafeCommonUi.onGoToHome = { CommonUi().goToHome(it) }
    }
}
