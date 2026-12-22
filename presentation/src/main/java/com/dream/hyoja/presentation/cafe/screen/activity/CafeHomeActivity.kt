package com.dream.hyoja.presentation.cafe.screen.activity

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.dream.hyoja.presentation.cafe.model.CafeModel
import com.dream.hyoja.presentation.common.util.CafeCommonUi
import com.dream.hyoja.presentation.common.util.CafeManualStepChecker
import com.dream.hyoja.presentation.databinding.ActivityCafeHomeBinding

class CafeHomeActivity : AppCompatActivity() {
    private var backPressedTime: Long = 0
    private lateinit var binding: ActivityCafeHomeBinding
    val common = CafeCommonUi()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCafeHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val view = this

        // 초반 매뉴얼 키
        val sharedPreferences = getSharedPreferences("HyoJaPreference", Context.MODE_PRIVATE)
        CafeManualStepChecker.first = sharedPreferences.getBoolean("First",true)

        binding.forHere.setOnClickListener{
            common.goToCafeHome1(view)
            CafeModel.pickOrMarket = true
        }

        binding.toGo.setOnClickListener{
            common.goToCafeHome1(view)
            CafeModel.pickOrMarket = false
        }
    }
    override fun onBackPressed() {
        super.onBackPressed()
        val currentTime = System.currentTimeMillis()
        val commonUi = CafeCommonUi()
        val view = this

        if (currentTime - backPressedTime < 2000) {
            commonUi.goToHome(view)
        } else {
            Toast.makeText(this, "한 번 더 누르면 메인화면으로 전환합니다", Toast.LENGTH_SHORT).show()
            backPressedTime = currentTime
        }
    }
}
