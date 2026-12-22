package com.dream.hyoja.presentation.common.util

import android.content.Context
import android.content.Intent
import android.util.Log
import com.dream.hyoja.presentation.cafe.screen.activity.CafeHome1Activity
import com.dream.hyoja.presentation.cafe.screen.activity.CafeHomeActivity

class CafeCommonUi {

    companion object {
        var onGoToHome: ((Context) -> Unit)? = null
    }

    fun goToHome(v: Context) {
        onGoToHome?.invoke(v)
    }

    fun goToCafe(v: Context) {
        val intent = Intent(v, CafeHomeActivity::class.java)
        v.startActivity(intent)
        Log.d("goToCafe", "카페 홈으로 전환")
    }

    fun goToCafeHome1(v: Context) {
        val intent = Intent(v, CafeHome1Activity::class.java)
        v.startActivity(intent)
        Log.d("goToCafe", "카페홈1로 전환")
    }
}
