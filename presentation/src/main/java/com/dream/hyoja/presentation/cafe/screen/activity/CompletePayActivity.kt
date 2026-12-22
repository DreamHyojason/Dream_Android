package com.dream.hyoja.presentation.cafe.screen.activity

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.dream.hyoja.presentation.common.util.CafeCommonUi
import com.dream.hyoja.presentation.databinding.ActivityCompletePayBinding

class CompletePayActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityCompletePayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val editor = getSharedPreferences("HyoJaPreference", Context.MODE_PRIVATE).edit()
        editor.putBoolean("First", false)

        binding.image.setOnClickListener{
            CafeCommonUi().goToCafe(this)
        }
    }

    private var backPressedTime:Long = 0
    override fun onBackPressed() {
        // 뒤로가기 막기
        val currentTime = System.currentTimeMillis()
        val commonUi = CafeCommonUi()
        val view = this

        if (currentTime - backPressedTime < 2000) {
            commonUi.goToHome(view)
            finish()
        } else {
            Toast.makeText(this, "한 번 더 누르면 메인화면으로 전환합니다", Toast.LENGTH_SHORT).show()
            backPressedTime = currentTime
        }
    }
}