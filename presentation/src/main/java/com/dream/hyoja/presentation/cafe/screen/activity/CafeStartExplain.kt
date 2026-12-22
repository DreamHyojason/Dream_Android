package com.dream.hyoja.presentation.cafe.screen.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.animation.AnimationUtils
import com.dream.hyoja.presentation.R
import com.dream.hyoja.presentation.databinding.ActivityCafeStartExplainBinding

class CafeStartExplain : AppCompatActivity() {
    lateinit var binding: ActivityCafeStartExplainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCafeStartExplainBinding.inflate(layoutInflater)

        // 기존의 blink.xml과 동일. 이번 작업에서만 수정함.
        val anim = AnimationUtils.loadAnimation(this, R.anim.cafe_blink)
        binding.forHere.startAnimation(anim)

        setContentView(binding.root)
    }
}