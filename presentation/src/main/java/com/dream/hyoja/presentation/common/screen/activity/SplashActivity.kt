package com.dream.hyoja.presentation.common.screen.activity

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.dream.hyoja.presentation.R
import com.dream.hyoja.presentation.common.util.CommonUi

class SplashActivity : AppCompatActivity() {

    private val commonUi = CommonUi()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            commonUi.goToHome(this)
            finish()
        }, 1000L)
    }
}