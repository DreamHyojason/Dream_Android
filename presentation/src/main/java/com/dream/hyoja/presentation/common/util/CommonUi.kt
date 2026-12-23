package com.dream.hyoja.presentation.common.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import com.dream.hyoja.fastfoods.testguideline.FastFoodPrcHome1Activity
import com.dream.hyoja.fastfoods.testguideline.FastFoodPrcHomeActivity
import com.dream.hyoja.presentation.cafe.screen.activity.CafeHome1Activity
import com.dream.hyoja.presentation.cafe.screen.activity.CafeHomeActivity
import com.dream.hyoja.presentation.cafe.screen.activity.CafeStartExplain
import com.dream.hyoja.presentation.common.screen.activity.MainActivity
import com.dream.hyoja.presentation.fastfoods.model.FastFoodModel
import com.dream.hyoja.presentation.fastfoods.screen.activity.Home.FastFoodHome1Activity
import com.dream.hyoja.presentation.fastfoods.screen.activity.Home.FastFoodHome2Activity
import com.dream.hyoja.presentation.fastfoods.screen.activity.Home.FastFoodHomeActivity
import com.dream.hyoja.presentation.fastfoods.screen.activity.Pay.FastFoodPayActivity
import kotlin.jvm.java

// 앱 전반적으로 사용하는 함수 모음 클래스
class CommonUi {
    // 홈으로 가는 함수
    fun goToHome(v: Context) {
        val intent = Intent(v, MainActivity::class.java)
        v.startActivity(intent)
        Log.d("goToHome", "홈 화면으로 전환")
    }


    fun goToFastFood(v: Context){
        val intent = Intent(v, FastFoodHomeActivity::class.java)
        v.startActivity(intent)
        Log.d("goToFastFood","패스트푸드 홈으로 전환")
    }

    fun goToFastFoodHome1(v: Context){
        FastFoodModel.foodSelectedList.clear()
        val intent = Intent(v, FastFoodHome1Activity::class.java)
        v.startActivity(intent)
        Log.d("goToFastFood","패스트푸드 홈으로 전환")
    }

    fun goToFastFoodPayHome(v: Context){
        val intent = Intent(v, FastFoodPayActivity::class.java)
        v.startActivity(intent)
        Log.d("goToFastFood","패스트푸드 홈으로 전환")
    }

    fun goToFastFoodHome1Button1(v: Context){
        val intent = Intent(v, FastFoodHome2Activity::class.java)
        v.startActivity(intent)
        Log.d("goToCinema","영화관 홈으로 전환")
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



    //    FastFoodPrc 모드
    fun goToPrcFastFood(activity: Activity) {
        val intent = Intent(activity, FastFoodPrcHomeActivity::class.java)
        activity.startActivity(intent)
        Log.d("goToFastFood", "패스트푸드 홈으로 전환")
    }

    fun goToPrcFastFood1(activity: Activity) {
        val intent = Intent(activity, FastFoodPrcHome1Activity::class.java)
        activity.startActivity(intent)
        Log.d("goToFastFood", "패스트푸드 홈1으로 전환")
    }

    fun makeRandomString(length: Int):String{
        val charset = ('0'..'9')+('a'..'z')+('A'..'Z')
        var string:String = List(length){charset.random()}.joinToString("")
        return string
    }



    fun goToCafeStartEx(v: Context) {
        val intent = Intent(v, CafeStartExplain::class.java)
        v.startActivity(intent)
        Log.d("goToAccountCreate", "회원가입 화면으로 전환")
    }

//    fun goToCafe(v: Context) {
//        val intent = Intent(v, CafeHomeActivity::class.java)
//        v.startActivity(intent)
//        Log.d("goToCafe", "카페 홈으로 전환")
//    }

    //설문조사
//    fun goToSurvey(v: Context) {
//        val intent = Intent(v, FastfoodSurveyGenderActivity::class.java)
//        v.startActivity(intent)
//        Log.d("goToSurveyGender", "설문조사_성별로 전환")
//    }
}